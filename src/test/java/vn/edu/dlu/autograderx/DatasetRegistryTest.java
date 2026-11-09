package vn.edu.dlu.autograderx;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.util.*;
import vn.edu.dlu.autograderx.adapters.data.*;
class DatasetRegistryTest {
 @TempDir Path temp;
 Path manifest(boolean overlap)throws Exception{var entries=new ArrayList<DatasetRegistry.Entry>();for(int i=0;i<4;i++){Path f=temp.resolve("s"+i+".cpp");Files.writeString(f,"// authored fixture "+i);entries.add(new DatasetRegistry.Entry("s"+i,"p"+i,overlap?"same-lineage":"l"+i,f.getFileName().toString(),Hashes.file(f),"CC0-1.0","authored-unit-fixture","REDISTRIBUTABLE","CONTROL"));}Path m=temp.resolve("manifest.json");Json.writeNew(m,new DatasetRegistry.Manifest(1,"unit",entries));return m;}
 @Test void sameSeedGivesSameLeakageFreeSplit()throws Exception{Path m=manifest(false);var r=new DatasetRegistry();var a=r.split(m,123);assertEquals("PASS",a.get("status"));assertEquals(a,r.split(m,123));assertEquals("PASS",a.get("leakageCheck"));}
 @Test void lineageAcrossProblemsStaysInSingleComponent()throws Exception{Path m=manifest(true);var r=new DatasetRegistry().split(m,123);assertEquals(1,r.get("groups"));assertEquals("INSUFFICIENT_INDEPENDENT_GROUPS",r.get("status"));}
 @Test void changedSourceHashRejected()throws Exception{Path m=manifest(false);Files.writeString(temp.resolve("s0.cpp"),"changed");assertThrows(Exception.class,()->new DatasetRegistry().validate(m));}
 @Test void importCreatesVerifiedNewSnapshot()throws Exception{Path m=manifest(false);Path dst=temp.resolve("imported");new DatasetRegistry().importDataset(m,dst);assertEquals(4,new DatasetRegistry().validate(dst.resolve("manifest.json")).entries().size());assertThrows(Exception.class,()->new DatasetRegistry().importDataset(m,dst));}
}
