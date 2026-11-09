package vn.edu.dlu.autograderx.domain.ports;
import java.util.Map;
public interface SimilarityAnalyzer {Map<String,Object> compare(String left,String right);}
