package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.util.zip.*;
import vn.edu.dlu.autograderx.adapters.archive.SafeArchive;
class ArchiveSecurityTest {
 @TempDir Path temp;
 Path zip(String name,String content)throws Exception{Path z=temp.resolve("case.zip");try(var o=new ZipOutputStream(Files.newOutputStream(z))){o.putNextEntry(new ZipEntry(name));o.write(content.getBytes(java.nio.charset.StandardCharsets.UTF_8));o.closeEntry();}return z;}
 @Test void traversalRejectedBeforeWrites()throws Exception{Path z=zip("../escape.cpp","bad");assertThrows(Exception.class,()->new SafeArchive().extract(z,temp.resolve("out")));assertFalse(Files.exists(temp.resolve("escape.cpp")));assertFalse(Files.exists(temp.resolve("out")));}
 @Test void decompressedQuotaRejected()throws Exception{Path z=zip("main.cpp","x".repeat(2000));assertThrows(Exception.class,()->new SafeArchive(new SafeArchive.Limits(10000,1000,1000,10,8)).extract(z,temp.resolve("out")));assertFalse(Files.exists(temp.resolve("out")));}
 @Test void windowsTraversalRejected()throws Exception{Path z=zip("..\\escape.cpp","bad");assertThrows(Exception.class,()->new SafeArchive().extract(z,temp.resolve("out")));}
 @Test void destinationMustNotExist()throws Exception{Path z=zip("main.cpp","int main(){}");Path dst=Files.createDirectory(temp.resolve("out"));Files.writeString(dst.resolve("keep"),"keep");assertThrows(Exception.class,()->new SafeArchive().extract(z,dst));assertEquals("keep",Files.readString(dst.resolve("keep")));}
 @Test void nestedAndUnicodeKept()throws Exception{Path z=zip("bài/src/main.cpp","int main(){}");var p=new SafeArchive().extract(z,temp.resolve("out"));assertTrue(Files.exists(p.resolve("bài/src/main.cpp")));}
}
