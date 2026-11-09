package vn.edu.dlu.autograderx.adapters.data;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.core.*;
import java.nio.file.*;
import java.io.*;
public final class Json {
 private Json(){}
 public static final ObjectMapper MAPPER=new ObjectMapper(JsonFactory.builder().streamReadConstraints(StreamReadConstraints.builder().maxNestingDepth(64).maxStringLength(2000000).build()).enable(StreamReadFeature.STRICT_DUPLICATE_DETECTION).build()).enable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES).enable(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS).configure(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY,true);
 public static byte[] bytes(Object o)throws IOException{return MAPPER.writeValueAsBytes(o);}
 public static String text(Object o)throws IOException{return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(o);}
 public static void writeNew(Path p,Object o)throws IOException{Files.write(p,bytes(o),StandardOpenOption.CREATE_NEW);}
 public static <T>T read(Path p,Class<T> type)throws IOException{if(Files.size(p)>32000000)throw new IOException("JSON file exceeds 32 MB");return MAPPER.readValue(Files.readAllBytes(p),type);}
}
