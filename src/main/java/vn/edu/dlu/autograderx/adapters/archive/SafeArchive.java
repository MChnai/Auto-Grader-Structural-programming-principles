package vn.edu.dlu.autograderx.adapters.archive;
import java.nio.file.*;
import java.util.*;
import java.io.*;
import org.apache.commons.compress.archivers.zip.*;
public final class SafeArchive {
 public record Limits(long archiveBytes,long totalBytes,long fileBytes,int files,int depth){public Limits{if(archiveBytes<1||totalBytes<1||fileBytes<1||files<1||depth<1)throw new IllegalArgumentException("archive limits invalid");}}
 private final Limits limits;
 public SafeArchive(){this(new Limits(16000000,64000000,4000000,1000,16));}
 public SafeArchive(Limits limits){this.limits=limits;}
 public Path extract(Path zip,Path destination)throws IOException{
  if(!Files.isRegularFile(zip,LinkOption.NOFOLLOW_LINKS)||Files.size(zip)>limits.archiveBytes())throw new IOException("ARCHIVE_SIZE_OR_TYPE");
  Path dst=destination.toAbsolutePath().normalize();if(Files.exists(dst,LinkOption.NOFOLLOW_LINKS))throw new IOException("DESTINATION_EXISTS");
  for(Path p=dst.getParent();p!=null;p=p.getParent())if(Files.isSymbolicLink(p))throw new IOException("DESTINATION_SYMLINK");
  try(ZipFile z=ZipFile.builder().setPath(zip).get()){
   var entries=Collections.list(z.getEntries());if(entries.isEmpty()||entries.size()>limits.files())throw new IOException("ARCHIVE_FILE_COUNT");
   Set<String> names=new HashSet<>();long declared=0;
   for(ZipArchiveEntry e:entries){String n=validate(e.getName());String key=n.toLowerCase(Locale.ROOT);if(!names.add(key))throw new IOException("ARCHIVE_DUPLICATE_PATH");
    int mode=e.getUnixMode()&0170000;if(e.isUnixSymlink()||(mode!=0&&mode!=0100000&&mode!=0040000)||e.getGeneralPurposeBit().usesEncryption()||!z.canReadEntryData(e))throw new IOException("ARCHIVE_UNSUPPORTED_ENTRY");
    long size=e.getSize();if(size<0||size>limits.fileBytes())throw new IOException("ARCHIVE_FILE_QUOTA");declared+=size;if(declared>limits.totalBytes())throw new IOException("ARCHIVE_TOTAL_QUOTA");
   }
   for(String n:names){String[] parts=n.split("/");String prefix="";for(int i=0;i<parts.length-1;i++){prefix+=parts[i];String current=prefix;if(names.contains(prefix)&&entries.stream().anyMatch(e->e.getName().equalsIgnoreCase(current)&&!e.isDirectory()))throw new IOException("ARCHIVE_PATH_COLLISION");prefix+="/";}}
   Files.createDirectories(dst.getParent());Path stage=Files.createTempDirectory(dst.getParent(),".extract-");
   try{long total=0;byte[] b=new byte[8192];for(ZipArchiveEntry e:entries){Path p=stage.resolve(validate(e.getName()));if(e.isDirectory()){Files.createDirectories(p);continue;}Files.createDirectories(p.getParent());long size=0;java.util.zip.CRC32 crc=new java.util.zip.CRC32();try(var in=z.getInputStream(e);var out=Files.newOutputStream(p,StandardOpenOption.CREATE_NEW)){for(int n;(n=in.read(b))!=-1;){size+=n;total+=n;if(size>limits.fileBytes()||total>limits.totalBytes())throw new IOException("ARCHIVE_ACTUAL_QUOTA");crc.update(b,0,n);out.write(b,0,n);}}if(size!=e.getSize())throw new IOException("ARCHIVE_SIZE_MISMATCH");if(e.getCrc()!=crc.getValue())throw new IOException("ARCHIVE_CRC_MISMATCH");}
    if(Files.exists(dst,LinkOption.NOFOLLOW_LINKS))throw new IOException("DESTINATION_EXISTS");Files.move(stage,dst);return dst;
   }finally{delete(stage);}
  }catch(IllegalArgumentException e){throw new IOException("ARCHIVE_INVALID_ENCODING",e);}
 }
 private String validate(String n)throws IOException{
  if(n==null||n.isBlank()||n.indexOf('\\')>=0||n.startsWith("/")||n.contains(":"))throw new IOException("ARCHIVE_PATH");
  String name=n.endsWith("/")?n.substring(0,n.length()-1):n;String[] parts=name.split("/",-1);if(parts.length>limits.depth())throw new IOException("ARCHIVE_DEPTH");
  for(String p:parts)if(p.isBlank()||p.equals(".")||p.equals("..")||p.endsWith(".")||p.endsWith(" ")||p.matches(".*[<>\"|?*\\x00-\\x1f].*")||p.toUpperCase(Locale.ROOT).matches("(CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(\\..*)?"))throw new IOException("ARCHIVE_PATH");return name;
 }
 public static void delete(Path p)throws IOException{if(p!=null&&Files.exists(p,LinkOption.NOFOLLOW_LINKS)){try(var s=Files.walk(p)){for(Path f:s.sorted(Comparator.reverseOrder()).toList())Files.deleteIfExists(f);}}}
}
