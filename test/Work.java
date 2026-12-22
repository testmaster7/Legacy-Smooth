package probe;
import net.minecraft.*;
import io.netty.buffer.*;
import legacy.smooth.*;
import java.util.*;
import org.joml.Matrix4f;
public class Work {
 static volatile int black;
 static void require(boolean ok){if(!ok)throw new AssertionError();}
 public static void run(){
  Random r=new Random(631);
  for(int n:new int[]{0,1,63,128,255,256,320,512,1024}){
   for(ByteBuf b:new ByteBuf[]{new class_2540(Unpooled.buffer()),Unpooled.wrappedBuffer(new byte[10000]).slice(11,9400).clear(),Unpooled.buffer(),Unpooled.directBuffer(),Unpooled.buffer().order(java.nio.ByteOrder.LITTLE_ENDIAN)}){
    long[] expected=new long[n];b.writeByte(3);
    for(int i=0;i<n;i++)b.writeLong(expected[i]=r.nextLong());
    b.writeByte(71);b.readByte();
    require(Arrays.equals(expected,class_2540.method_68088(b,new long[n])) && b.readByte()==71);
    b.release();
   }
  }
  ByteBuf bad=Unpooled.buffer().writeZero(1023);
  try {class_2540.method_68088(bad,new long[128]);throw new AssertionError();}
  catch(IndexOutOfBoundsException expected){require(bad.readerIndex()==1016);}finally{bad.release();}
  class_238[] boxes=new class_238[4096];
  class_4604 f=new class_4604(new Matrix4f().rotateY(.1f),new Matrix4f().perspective(1.3f,1.6f,.05f,256f));
  f.method_23088(3.5,2,-1);
  for(int j=0;j<32;j++){
   for(int i=0;i<boxes.length;i++){
    double x=r.nextDouble()*160-80,y=r.nextDouble()*110-55,z=r.nextDouble()*200-160;
    class_238 box=boxes[i]=new class_238(x,y,z,x+1,y+2,z+1);
    Cache.enabled=false;boolean expected=f.method_23093(box);Cache.enabled=true;require(f.method_23093(box)==expected);
   }
  }
  byte[] src=new byte[4096];r.nextBytes(src);ByteBuf b=new class_2540(Unpooled.wrappedBuffer(src));long[] dst=new long[512];
  for(int t=0;t<14;t++){
   Cache.enabled=(t%4==1||t%4==2);
   int sum=0;
   long begin=System.nanoTime();
   for(int i=0;i<25000;i++){b.readerIndex(0);sum+=(int)class_2540.method_68088(b,dst)[i&511];}
   long middle=System.nanoTime();
   for(int i=0;i<300;i++)for(var box:boxes)if(f.method_23093(box))sum++;
   long end=System.nanoTime();black=sum;
   System.out.printf(Locale.ROOT,"BENCH %s bulk %.2f frustum %.2f%n",Cache.enabled,(middle-begin)/1e6,(end-middle)/1e6);
  }
  Cache.enabled=true;b.release();System.out.println("WORK PASS");
 }
}
