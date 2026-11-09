package vn.edu.dlu.autograderx;
public final class IoFixture {
 public static void main(String[] args)throws Exception{
  switch(args[0]){
   case "eof"->System.out.print(System.in.readAllBytes().length);
   case "large"->{Thread err=new Thread(()->{for(int i=0;i<20000;i++)System.err.print("eeeeeeee");});err.start();for(int i=0;i<20000;i++)System.out.print("oooooooo");err.join();}
   case "wait"->{System.out.println(ProcessHandle.current().pid());System.out.flush();Thread.sleep(60000);}
   default->throw new IllegalArgumentException();
  }
 }
}
