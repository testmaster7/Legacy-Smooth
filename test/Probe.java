package probe;
import net.minecraft.*;
import legacy.smooth.Cache;
public class Probe implements net.fabricmc.api.ClientModInitializer {
 static int reads;
 public void onInitializeClient(){
  for(Class<?> k:new Class[]{class_3940.class,class_638.class,class_703.class,class_702.class,class_757.class,class_327.class,class_2540.class,class_4604.class,class_4543.class,class_640.class}){
   if(java.util.Arrays.stream(k.getDeclaredMethods()).noneMatch(m->m.getName().contains("smooth$")))throw new AssertionError(k);
   System.out.println("PROBE transformed "+k);
  }
  class_11768 glyph=new class_11768(){
   public class_379 method_73398(){return ()->6f;}
   public class_11767.class_12238 method_73399(float x,float y,int a,int b,class_2583 style,float c,float d){throw new AssertionError();}
  };
  class_11603 font=new class_11603(){
   public class_11768 method_72736(int cp){reads++;return glyph;}
   public class_11768 method_72737(class_5819 random,int i){return glyph;}
  };
  class_327 renderer=new class_327(new class_327.class_11602(){
   public class_11603 method_72735(class_11719 id){return font;}
   public class_11769 method_73366(){return null;}
  });
  Cache c=Cache.LOCAL.get();
  for(int i=0;i<2;i++){
   reads=0;
   if(i==1)c.frame();
   for(int n=0;n<100;n++)if(renderer.method_1727("Legacy Smooth")!=78)throw new AssertionError();
   c.finish();
   System.out.println("PROBE glyphs "+reads);
   if(reads!=(i==0?1300:13))throw new AssertionError();
  }
  c.frame();reads=0;for(int i=0;i<100;i++){if(renderer.method_1727("64")!=12)throw new AssertionError();} c.finish(); if(reads!=2)throw new AssertionError();System.out.println("COUNTS PASS");
  Work.run();System.out.println("PROBE PASS");
 }
}
