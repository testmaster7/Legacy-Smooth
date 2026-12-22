package probe;
import net.minecraft.*;
import java.util.*;
import legacy.smooth.Cache;
public class SceneCheck {
 static int frame;
 static long mark;
 static final long[] times=new long[80];
 static final Random random=new Random(772);
 static int sum;
 static void biome(class_638 w){
  var access=w.method_22385();
  try{
   var fn=class_4543.class.getDeclaredMethod("method_38106",long.class,int.class,int.class,int.class,double.class,double.class,double.class);fn.setAccessible(true);
   var o=new legacy.smooth.Offsets();
   for(int i=0;i<50000;i++){
    long seed=random.nextLong();int x=random.nextInt(),y=random.nextInt(),z=random.nextInt();
    double a=random.nextInt(8)*.25-1,b=random.nextInt(8)*.25-1,d=random.nextInt(8)*.25-1;
    double expected=(double)fn.invoke(null,seed,x,y,z,a,b,d);
    if(expected!=o.distance(seed,x,y,z,a,b,d)||expected!=o.distance(seed,x,y,z,a,b,d))throw new AssertionError("offset");
   }
   System.out.println("OFFSET PASS");
  }catch(Exception ex){throw new RuntimeException(ex);}
  var p=new class_2338.class_2339();
  for(int i=0;i<50000;i++){
   p.method_10103(random.nextInt(192)-144,random.nextInt(180)-40,random.nextInt(192)-30);
   Cache.enabled=false;var a=access.method_22393(p);
   Cache.enabled=true;
   if(a!=access.method_22393(p)||a!=access.method_22393(p))throw new AssertionError("Biome mismatch");
  }
  System.out.println("BIOME PASS");
  for(int j=0;j<10;j++){
   Cache.enabled=j%4==1||j%4==2;long start=System.nanoTime();
   for(int repeat=0;repeat<15;repeat++)for(int z=48;z<64;z++)for(int x=-56;x<-40;x++)
    for(int dz=-3;dz<=3;dz++)for(int dx=-3;dx<=3;dx++){
     p.method_10103(x+dx,69,z+dz);
     sum+=System.identityHashCode(access.method_22393(p));
    }
   System.out.printf(Locale.ROOT,"BIOMETIME %s %.2f%n",Cache.enabled,(System.nanoTime()-start)/1e6);
  }
  Cache.enabled=true;
 }
 public static void tick(class_310 c){
  if(frame==12){biome(c.field_1687);Pressure.check(c.field_1687);}
  int index=frame-100;
  long now=System.nanoTime();
  if(index>=0){
   if(index>0)times[(index-1)%80]=now-mark;
   if(index%80==0){
    if(index>0){
     long total=Arrays.stream(times).sum();Arrays.sort(times);
     System.out.printf(Locale.ROOT,"FRAMES %s %.3f %.3f %.3f%n",Cache.enabled,total/8e7,times[75]/1e6,times[79]/1e6);
    }
    if(index==640){c.method_1592();return;}
    Cache.enabled=index/80%4==1||index/80%4==2;
   }
  }
  if(index>=-20 && index%4==0){
   var player=c.field_1724;
   for(int i=0;i<100;i++)c.field_1713.method_3056(class_2398.field_11220,player.method_23317(),player.method_23318()+1.5,player.method_23321()+3,0.01,0.04,0.01);
  }
  mark=now;frame++;
 }
}
