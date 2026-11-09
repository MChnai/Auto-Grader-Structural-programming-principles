package vn.edu.dlu.autograderx.application;
import java.util.*;
public final class OutputComparator {
 private OutputComparator(){}
 public static boolean matches(String actual,String expected,String mode,double abs,double rel){
  Objects.requireNonNull(actual);Objects.requireNonNull(expected);
  return switch(mode){case "EXACT"->actual.equals(expected);case "TRAILING"->normalize(actual).equals(normalize(expected));case "FLOAT"->numeric(actual,expected,abs,rel);default->throw new IllegalArgumentException("comparison unsupported");};
 }
 private static String normalize(String s){String t=s.replace("\r\n","\n").replace('\r','\n');return String.join("\n",Arrays.stream(t.split("\n",-1)).map(String::stripTrailing).toList()).stripTrailing();}
 private static boolean numeric(String a,String b,double abs,double rel){
  String[] x=a.strip().split("\\s+"),y=b.strip().split("\\s+");if(x.length!=y.length)return false;
  for(int i=0;i<x.length;i++){try{double u=Double.parseDouble(x[i]),v=Double.parseDouble(y[i]);if(!Double.isFinite(u)||!Double.isFinite(v)||Math.abs(u-v)>Math.max(abs,rel*Math.abs(v)))return false;}catch(NumberFormatException e){return false;}}return true;
 }
}
