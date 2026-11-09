package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.util.*;
import org.apache.commons.compress.archivers.zip.*;
import vn.edu.dlu.autograderx.adapters.archive.SafeArchive;
class ArchiveExtendedTest {
 @TempDir Path temp;
 Path zip(List<ZipArchiveEntry> entries)throws Exception{Path z=temp.resolve("archive.zip");try(var o=new ZipArchiveOutputStream(z)){for(var e:entries){o.putArchiveEntry(e);o.write("data".getBytes());o.closeArchiveEntry();}}return z;}
 @Test void symlinkRejectedDuringPreflight()throws Exception{var e=new ZipArchiveEntry("link.cpp");e.setUnixMode(0120777);Path z=zip(List.of(e));assertThrows(Exception.class,()->new SafeArchive().extract(z,temp.resolve("out")));assertFalse(Files.exists(temp.resolve("out")));}
 @Test void duplicatePathsRejectedDuringPreflight()throws Exception{Path z=zip(List.of(new ZipArchiveEntry("main.cpp"),new ZipArchiveEntry("MAIN.cpp")));assertThrows(Exception.class,()->new SafeArchive().extract(z,temp.resolve("out")));assertFalse(Files.exists(temp.resolve("out")));}
 @Test void directoryFileCollisionRejected()throws Exception{Path z=zip(List.of(new ZipArchiveEntry("src"),new ZipArchiveEntry("src/main.cpp")));assertThrows(Exception.class,()->new SafeArchive().extract(z,temp.resolve("out")));assertFalse(Files.exists(temp.resolve("out")));}
 @Test void pathDepthQuotaRejected()throws Exception{Path z=zip(List.of(new ZipArchiveEntry("a/b/c/main.cpp")));assertThrows(Exception.class,()->new SafeArchive(new SafeArchive.Limits(10000,10000,10000,10,3)).extract(z,temp.resolve("out")));}
 @Test void windowsDevicePathRejected()throws Exception{Path z=zip(List.of(new ZipArchiveEntry("CON.cpp")));assertThrows(Exception.class,()->new SafeArchive().extract(z,temp.resolve("out")));}
 @Test void corruptedZipRejected()throws Exception{Path z=temp.resolve("bad.zip");Files.writeString(z,"not a zip");assertThrows(Exception.class,()->new SafeArchive().extract(z,temp.resolve("out")));}
}
