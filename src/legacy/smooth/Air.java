package legacy.smooth;
import net.minecraft.*;

/** Reuse exact swept-volume tests only during one synchronous client particle tick. */
public final class Air {
    private static final ThreadLocal<Air> LOCAL=ThreadLocal.withInitial(Air::new);
    private static volatile Thread owner;
    private final long[] keys=new long[2048];
    private final byte[] flags=new byte[2048];
    private class_638 world;
    public static void begin(){
        Air a=LOCAL.get();
        a.world=null;
        java.util.Arrays.fill(a.flags,(byte)0);
        owner=Thread.currentThread();
    }
    public static void end(){owner=null;LOCAL.get().world=null;}
    public static void invalidate(){if(owner==Thread.currentThread())end();}
    public static boolean clear(class_638 w,class_238 b,class_243 v){
        if(owner!=Thread.currentThread() || w.method_27982())return false;
        int x0=low(b.field_1323,v.field_1352), y0=low(b.field_1322,v.field_1351), z0=low(b.field_1321,v.field_1350);
        int x1=high(b.field_1320,v.field_1352),y1=high(b.field_1325,v.field_1351),z1=high(b.field_1324,v.field_1350);
        if(x1-x0>3||y1-y0>3||z1-z0>3||x1<x0||y1<y0||z1<z0||
          x0 < -29999980 || x1>29999980 || z0 < -29999980 || z1>29999980 || y0 < -2048 || y1>2047)return false;
        Air a=LOCAL.get();
        if(a.world==null)a.world=w;
        if(a.world!=w)return false;
        // 26 + 26 + 12 bits, with independently checked extent bits in the value.
        long key=((long)x0<<38)|(((long)z0&0x3ffffffL)<<12)|(y0&4095);
        int size=(x1-x0)|((y1-y0)<<2)|((z1-z0)<<4);
        int i=((x0&15)|((z0&15)<<4)|((size&1)<<8)|((size&16)<<5)|((size&4)<<8)) ^ ((y0*113)&2047);
        int flags=a.flags[i]&255;
        if(flags!=0 && a.keys[i]==key && (flags&63)==size)return (flags&128)!=0;
        boolean empty=scan(w,x0,y0,z0,x1,y1,z1);
        a.keys[i]=key;
        a.flags[i]=(byte)(size|(empty?128:64));
        return empty;
    }
    private static boolean scan(class_638 w,int x0,int y0,int z0,int x1,int y1,int z1){
        for(int cx=x0>>4;cx<=x1>>4;cx++)for(int cz=z0>>4;cz<=z1>>4;cz++){
            class_2818 chunk=w.method_2935().method_2857(cx,cz,class_2806.field_12803,false);
            if(chunk==null)return false;
            class_2826[] sections=chunk.method_12006();
            int start=chunk.method_31602(y0),end=chunk.method_31602(y1);
            if(start<0||end>=sections.length)return false;
            for(int s=start;s<=end;s++){
                class_2826 section=sections[s];
                if(section.method_38292())continue;
                int a=Math.max(x0,cx<<4),d=Math.min(x1,(cx<<4)+15);
                int e=Math.max(z0,cz<<4),f=Math.min(z1,(cz<<4)+15);
                int top=s==end?y1&15:15;
                for(int y=s==start?y0&15:0;y<=top;y++)
                    for(int z=e;z<=f;z++)for(int x=a;x<=d;x++)
                        if(section.method_12254(x&15,y,z&15).method_26204()!=class_2246.field_10124)return false;
            }
        }
        return true;
    }
    private static int low(double p,double delta){return class_3532.method_15357(p+Math.min(0,delta)-1e-7)-1;}
    private static int high(double p,double delta){return class_3532.method_15357(p+Math.max(0,delta)+1e-7)+1;}
}
