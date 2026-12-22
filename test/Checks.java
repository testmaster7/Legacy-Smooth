import legacy.smooth.Cache;
public class Checks {
 public static void main(String[] args) throws Exception {
  Cache c=Cache.LOCAL.get();
  Object w=new Object(),other=new Object();
  assert c.light(w,0,0,0)==-1;
  c.begin();
  c.put(w,-1,64,0,0);
  assert c.light(w,-1,64,0)==0;
  assert c.light(other,-1,64,0)==-1;
  assert c.light(w,0,64,0)==-1;
  c.end(); c.begin(); assert c.light(w,-1,64,0)==-1;
  int hits=0;
  for(int i=0;i<4096;i++){
   int x=(i%8)-4,y=(i/8)%4,z=(i/32)%4;
   int want=(x+4)*16+y+4*z;
   int got=c.light(w,x,y,z);
   if(got==-1)c.put(w,x,y,z,want);else{hits++;assert got==want;}
  }
  System.out.println("Repeated positions hits: "+hits+"/4096");assert hits>3000;
  c.end(); c.frame();
  c.store(w,"Aa",30);assert c.width(w,new String("Aa"))==30;
  assert c.width(w,"BB")==-1 && c.width(other,"Aa")==-1;
  Thread t=new Thread(()->{if(Cache.LOCAL.get()==c)Runtime.getRuntime().halt(2);});
  t.start();t.join();c.finish();c.frame();assert c.width(w,"Aa")==-1;c.finish();
  legacy.smooth.Trial.start(true);for(int i=0;i<=3000;i++)legacy.smooth.Trial.sample(true,1+i*10000000L);assert legacy.smooth.Trial.results[1].equals("100 FPS    p95 10.0 ms    p99 10.0 ms");
  legacy.smooth.Trial.start(false);
  legacy.smooth.Trial.sample(true,1);
  for(int ms:new int[]{30,45,39})legacy.smooth.Trial.ping(ms);
  legacy.smooth.Trial.sample(true,30000000001L);
  assert legacy.smooth.Trial.details[0].contains("Tab 38 ms   Δ 11 ms   n=3");
  System.out.println("Checks passed");
 }
}
