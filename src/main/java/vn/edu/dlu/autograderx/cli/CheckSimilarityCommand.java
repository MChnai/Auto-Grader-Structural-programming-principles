package vn.edu.dlu.autograderx.cli;
import picocli.CommandLine.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.Callable;
import vn.edu.dlu.autograderx.adapters.app.LocalAssessmentFacade;
import vn.edu.dlu.autograderx.adapters.data.*;
import vn.edu.dlu.autograderx.adapters.similarity.TokenSimilarity;
@Command(name="similarity",aliases="check-plagiarism",mixinStandardHelpOptions=true,description="Token Winnowing similarity; human review only")
public final class CheckSimilarityCommand extends AutoGraderCommand.Base implements Callable<Integer>{
 @Parameters(arity="2..*") List<Path> archives;@Option(names="--threshold",defaultValue="40") double threshold;@Option(names={"-o","--output"}) Path output;
 public Integer call()throws Exception{
  if(!Double.isFinite(threshold)||threshold<0||threshold>100||archives.size()>100)throw new IllegalArgumentException("threshold 0..100 and <=100 ZIPs");var facade=new LocalAssessmentFacade();List<Map<String,String>> sources=new ArrayList<>();Set<String> seen=new HashSet<>();
  for(Path archive:archives){String hash=Hashes.file(archive);if(!seen.add(hash))continue;sources.add(facade.readSources(archive));}if(sources.size()<2)throw new IllegalArgumentException("need two distinct submission contents");
  List<Object> pairs=new ArrayList<>();var analyzer=new TokenSimilarity();for(int i=0;i<sources.size();i++)for(int j=i+1;j<sources.size();j++){var p=new LinkedHashMap<>(analyzer.compareFiles(sources.get(i),sources.get(j),Set.of()));p.put("leftId","submission-"+i);p.put("rightId","submission-"+j);p.put("reviewSuggested",p.get("tokenScore")!=null&&(double)p.get("tokenScore")*100>=threshold);pairs.add(p);}
  var result=Map.of("schemaVersion",1,"thresholdPercent",threshold,"pairs",pairs,"scoringEffect","NONE");if(output!=null){String text=Json.text(result);if(output.toString().endsWith(".html"))text="<!doctype html><html lang=\"vi\"><meta charset=\"utf-8\"><title>Code similarity</title><h1>Code similarity</h1><p>Human review required; no automatic plagiarism verdict.</p><pre>"+text.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")+"</pre></html>";writeNew(output,text);}emit(result);return 0;
 }
}
