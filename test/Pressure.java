package probe;
import legacy.smooth.*;
import net.minecraft.*;
import java.util.*;
public class Pressure {
 static volatile int result;
 public static void check(class_638 w){
  var r=new Random(703);
  int count=0;Air.begin();
  var v=new class_243(0.074,-0.17,-0.05);
  class_238[] boxes=new class_238[4096];
  for(int i=0;i<20000;i++){
   double x=-50+r.nextDouble()*10,y=60+r.nextDouble()*32,z=53+r.nextDouble()*10;
   var b=new class_238(x,y,z,x+0.18,y+0.18,z+0.18);
   class_243 d=new class_243(r.nextDouble()-0.5,r.nextDouble()-0.5,r.nextDouble()-0.5);
   if(Air.clear(w,b,d)){
    if(!class_1297.method_20736(null,d,b,w,List.of()).equals(d))throw new AssertionError("Collision");
    count++;
   }
   if(i<4096)boxes[i]=new class_238(x,73,z,x+.15,73.15,z+.15);
  }
  Air.end();
  if(count==0 || count==20000)throw new AssertionError("Air test coverage");
  System.out.println("AIR PASS "+count);
  var bean=(com.sun.management.ThreadMXBean)java.lang.management.ManagementFactory.getThreadMXBean();
  long id=Thread.currentThread().threadId();
  for(int j=0;j<12;j++){
   boolean fast=j%4==1||j%4==2;
   Cache.enabled=fast;
   int total=0;
   var manager=w.method_2935();
   long begin=System.nanoTime();
   for(int repeat=0;repeat<800;repeat++)for(int i=0;i<1024;i++)
    if(manager.method_2857((i&15)-11,(i>>4&15)-4,class_2806.field_12803,false)!=null)total++;
   long m=System.nanoTime(),bytes=bean.getThreadAllocatedBytes(id);
   for(int n=0;n<10;n++){if(fast)Air.begin();for(var box:boxes){
    var vec=fast && Air.clear(w,box,v)?v:class_1297.method_20736(null,v,box,w,List.of());
    if(vec.field_1351==v.field_1351)total++;
   }
   if(fast)Air.end();}
   long dt=System.nanoTime()-m,allocated=bean.getThreadAllocatedBytes(id)-bytes;
   result=total;
   System.out.printf(Locale.ROOT,"LOAD %s chunk %.3f air %.3f bytes %d total %d%n",fast,(m-begin)/1e6,dt/1e6,allocated,total);
  }
  Cache.enabled=true;
 }
}
