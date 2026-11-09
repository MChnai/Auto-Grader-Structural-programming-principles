package vn.edu.dlu.autograderx.domain;
import java.nio.file.Path;
public record Submission(String id,Path archive,String sha256) {
 public Submission {if(id==null||!id.matches("[A-Za-z0-9_-]{1,64}")||archive==null||sha256==null||!sha256.matches("[a-f0-9]{64}"))throw new IllegalArgumentException("submission id/archive/sha256 invalid");}
}
