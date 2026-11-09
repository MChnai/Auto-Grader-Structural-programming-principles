package vn.edu.dlu.autograderx.adapters.data;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
public final class Hashes {
 private Hashes(){}
 private static MessageDigest digest(){try{return MessageDigest.getInstance("SHA-256");}catch(NoSuchAlgorithmException e){throw new IllegalStateException(e);}}
 public static String of(byte[] b){return HexFormat.of().formatHex(digest().digest(b));}
 public static String text(String s){return of(s.getBytes(StandardCharsets.UTF_8));}
 public static String file(Path p)throws IOException{var d=digest();try(var in=Files.newInputStream(p)){byte[] b=new byte[8192];for(int n;(n=in.read(b))!=-1;)d.update(b,0,n);}return HexFormat.of().formatHex(d.digest());}
 public static String tree(Path root)throws IOException{var m=new TreeMap<String,String>();try(var s=Files.walk(root)){for(Path p:s.sorted().toList()){if(Files.isSymbolicLink(p))throw new IOException("source symlink rejected");if(Files.isRegularFile(p))m.put(root.relativize(p).toString().replace('\\','/'),file(p));}}return of(Json.bytes(m));}
}
