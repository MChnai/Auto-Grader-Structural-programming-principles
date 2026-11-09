package vn.edu.dlu.autograderx.adapters.sandbox;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
/** Runs trusted infrastructure clients only. Never accepts a submission executable. */
public final class ProcessIo {
 public record Result(int exitCode,String stdout,String stderr,long wallMs,boolean timedOut,boolean outputExceeded){}
 public Result run(List<String> command,byte[] input,Duration timeout,int byteLimit,Runnable abort)throws IOException,InterruptedException{
  if(timeout.isZero()||timeout.isNegative()||byteLimit<1)throw new IllegalArgumentException("process limits invalid");
  long started=System.nanoTime();Process process=new ProcessBuilder(command).start();var pool=Executors.newVirtualThreadPerTaskExecutor();
  AtomicLong count=new AtomicLong();AtomicBoolean overflow=new AtomicBoolean();ByteArrayOutputStream stdout=new ByteArrayOutputStream(),stderr=new ByteArrayOutputStream();
  Future<?> out=pool.submit(()->drain(process.getInputStream(),stdout,count,byteLimit,overflow,process,abort));
  Future<?> err=pool.submit(()->drain(process.getErrorStream(),stderr,count,byteLimit,overflow,process,abort));
  Future<?> writer=pool.submit(()->{try(var stdin=process.getOutputStream()){stdin.write(input);stdin.flush();}catch(IOException ignored){}});
  boolean timedOut=false;
  try{
   if(!process.waitFor(timeout.toMillis(),TimeUnit.MILLISECONDS)){timedOut=true;abort.run();kill(process);process.waitFor(2,TimeUnit.SECONDS);}
   await(out);await(err);await(writer);
   return new Result(process.isAlive()?-1:process.exitValue(),stdout.toString(StandardCharsets.UTF_8),stderr.toString(StandardCharsets.UTF_8),TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-started),timedOut,overflow.get());
  }catch(InterruptedException e){Thread.interrupted();abort.run();kill(process);Thread.currentThread().interrupt();throw e;}
  finally{kill(process);try{process.getInputStream().close();process.getErrorStream().close();process.getOutputStream().close();}catch(IOException ignored){}pool.shutdownNow();}
 }
 private static void await(Future<?> f)throws InterruptedException,IOException{try{f.get(3,TimeUnit.SECONDS);}catch(TimeoutException e){f.cancel(true);throw new IOException("infrastructure stream did not close",e);}catch(ExecutionException e){throw new IOException("infrastructure I/O failed",e.getCause());}}
 private static void drain(InputStream in,ByteArrayOutputStream dst,AtomicLong count,int limit,AtomicBoolean exceeded,Process process,Runnable abort){
  try(in){byte[] b=new byte[8192];for(int n;(n=in.read(b))!=-1;){long before=count.getAndAdd(n);int keep=(int)Math.max(0,Math.min(n,limit-before));if(keep>0)dst.write(b,0,keep);if(before+n>limit&&exceeded.compareAndSet(false,true)){kill(process);abort.run();}}}catch(IOException ignored){}
 }
 private static void kill(Process p){p.descendants().forEach(ProcessHandle::destroyForcibly);if(p.isAlive())p.destroyForcibly();}
}
