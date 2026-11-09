package vn.edu.dlu.autograderx.adapters.similarity;
import java.util.*;
import vn.edu.dlu.autograderx.adapters.data.Hashes;
import vn.edu.dlu.autograderx.domain.ports.SimilarityAnalyzer;
public final class TokenSimilarity implements SimilarityAnalyzer {
 public record Token(String value,int start,int end,int line,int column){}
 public record Fingerprint(String hash,String file,int start,int end,int line,int column){}
 private static final Set<String> KEYWORDS=Set.of(("alignas alignof and and_eq asm atomic_cancel atomic_commit atomic_noexcept auto bitand bitor bool break case catch char char8_t char16_t char32_t class compl concept const consteval constexpr constinit const_cast continue co_await co_return co_yield decltype default delete do double dynamic_cast else enum explicit export extern false float for friend goto if inline int long mutable namespace new noexcept not not_eq nullptr operator or or_eq private protected public reflexpr register reinterpret_cast requires return short signed sizeof static static_assert static_cast struct switch synchronized template this thread_local throw true try typedef typeid typename union unsigned using virtual void volatile wchar_t while xor xor_eq").split(" "));
 private static final List<String> OPS=List.of("<=>",">>=","<<=","->*","...","::","++","--","->",".*","&&","||","==","!=","<=",">=","+=","-=","*=","/=","%=","&=","|=","^=","<<",">>");
 private final int k,w;
 public TokenSimilarity(){this(5,4);}public TokenSimilarity(int k,int w){if(k<1||w<1||k>128||w>128)throw new IllegalArgumentException("k/w invalid");this.k=k;this.w=w;}
 public List<Token> tokenize(String text){
  if(text.length()>4000000)throw new IllegalArgumentException("source exceeds tokenization quota");List<Token> tokens=new ArrayList<>();int i=0,line=1,column=1;
  while(i<text.length()){
   int start=i,ln=line,col=column;char c=text.charAt(i);String value=null;
   if(Character.isWhitespace(c)){i++;}
   else if(text.startsWith("//",i)){int end=text.indexOf('\n',i+2);i=end<0?text.length():end;}
   else if(text.startsWith("/*",i)){int end=text.indexOf("*/",i+2);if(end<0)throw new IllegalArgumentException("UNSUPPORTED: unterminated comment");i=end+2;}
   else if(c=='#'&&(i==0||text.substring(Math.max(0,text.lastIndexOf('\n',i-1)+1),i).isBlank())){do{int end=text.indexOf('\n',i);if(end<0){i=text.length();break;}boolean continuation=end>0&&text.charAt(end-1)=='\\';i=end+1;if(!continuation)break;}while(i<text.length());}
   else if(text.startsWith("R\"",i)){int open=text.indexOf('(',i+2);if(open<0||open-i>18)throw new IllegalArgumentException("UNSUPPORTED raw string");String delimiter=text.substring(i+2,open);int end=text.indexOf(")"+delimiter+"\"",open+1);if(end<0)throw new IllegalArgumentException("UNSUPPORTED raw string");i=end+delimiter.length()+2;value="STR";}
   else if(c=='\"'||c=='\''){char quote=c;i++;boolean ended=false;while(i<text.length()){char q=text.charAt(i++);if(q=='\\'&&i<text.length()){i++;continue;}if(q==quote){ended=true;break;}}if(!ended)throw new IllegalArgumentException("UNSUPPORTED unterminated literal");value=quote=='\"'?"STR":"CHAR";}
   else if(Character.isJavaIdentifierStart(c)){i++;while(i<text.length()&&Character.isJavaIdentifierPart(text.charAt(i)))i++;String word=text.substring(start,i);value=KEYWORDS.contains(word)?word:"ID";}
   else if(Character.isDigit(c)){i++;while(i<text.length()&&(Character.isLetterOrDigit(text.charAt(i))||text.charAt(i)=='.'||text.charAt(i)=='\''))i++;value="NUM";}
   else{String found=null;for(String op:OPS)if(text.startsWith(op,i)){found=op;break;}if(found==null)found=String.valueOf(c);i+=found.length();value=found;}
   for(int j=start;j<i;j++){if(text.charAt(j)=='\n'){line++;column=1;}else column++;}if(value!=null)tokens.add(new Token(value,start,i,ln,col));
  }return List.copyOf(tokens);
 }
 public List<Fingerprint> fingerprints(String file,String source){var t=tokenize(source);if(t.size()<k)return List.of();List<Fingerprint> grams=new ArrayList<>();
  for(int i=0;i<=t.size()-k;i++){String joined=String.join("\u0000",t.subList(i,i+k).stream().map(Token::value).toList());var a=t.get(i);grams.add(new Fingerprint(Hashes.text(joined),file,a.start(),t.get(i+k-1).end(),a.line(),a.column()));}
  var selected=new LinkedHashMap<Integer,Fingerprint>();int width=Math.min(w,grams.size());for(int i=0;i<=grams.size()-width;i++){int min=i;for(int j=i;j<i+width;j++)if(grams.get(j).hash().compareTo(grams.get(min).hash())<=0)min=j;selected.put(min,grams.get(min));}return List.copyOf(selected.values());
 }
 public Map<String,Object> compare(String left,String right){return compareFiles(Map.of("left.cpp",left),Map.of("right.cpp",right),Set.of());}
 public Map<String,Object> compareFiles(Map<String,String> left,Map<String,String> right,Set<String> templateHashes){
  List<Fingerprint> a=new ArrayList<>(),b=new ArrayList<>();left.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(e->a.addAll(fingerprints(e.getKey(),e.getValue())));right.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(e->b.addAll(fingerprints(e.getKey(),e.getValue())));
  var ah=new TreeSet<String>();a.forEach(x->{if(!templateHashes.contains(x.hash()))ah.add(x.hash());});var bh=new TreeSet<String>();b.forEach(x->{if(!templateHashes.contains(x.hash()))bh.add(x.hash());});var common=new TreeSet<>(ah);common.retainAll(bh);var union=new TreeSet<>(ah);union.addAll(bh);
  Map<String,Object> r=new LinkedHashMap<>();r.put("schemaVersion",1);r.put("modelVersion","token-winnowing-1");r.put("k",k);r.put("w",w);r.put("status",ah.isEmpty()||bh.isEmpty()?"UNSUPPORTED":"EXPERIMENTAL");r.put("tokenScore",ah.isEmpty()||bh.isEmpty()?null:common.size()/(double)union.size());r.put("astScore",null);r.put("cfgScore",null);r.put("behaviorScore",null);r.put("fusionScore",null);r.put("matchesLeft",a.stream().filter(x->common.contains(x.hash())).limit(500).toList());r.put("matchesRight",b.stream().filter(x->common.contains(x.hash())).limit(500).toList());r.put("matchedFingerprintCount",common.size());r.put("caveat","Similarity suggests manual review; no plagiarism decision or score penalty. AST/CFG/behavior fusion has not been evaluated.");return r;
 }
}
