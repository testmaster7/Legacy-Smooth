package legacy.smooth;

import java.util.Arrays;

/** One short-lived pass per thread. No world, renderer or text survives its pass. */
public final class Cache {
    public static final ThreadLocal<Cache> LOCAL = ThreadLocal.withInitial(Cache::new);
    public static volatile boolean enabled=true;
    public static final boolean LIGHT = !Boolean.getBoolean("legacySmooth.disableLight");
    public static final boolean TEXT = !Boolean.getBoolean("legacySmooth.disableText");
    private final int[] xs=new int[1024], ys=new int[1024], zs=new int[1024],
            lights=new int[1024], stamps=new int[1024];
    private int epoch;
    private Object world, font;
    private boolean particles, measuring;
    private final String[] keys=new String[128];
    private final int[] widths=new int[128];

    public void begin() {
        world=null;
        particles=true;
        if (++epoch==0) { Arrays.fill(stamps,0); epoch=1; }
    }
    public void end() { particles=false; world=null; }
    public boolean active() { return particles; }
    private static int index(int x,int y,int z) {
        int h=x*73856093 ^ y*19349663 ^ z*83492791;
        return (h ^ (h>>>16)) & 1023;
    }
    public int light(Object level,int x,int y,int z) {
        if (!particles || level==null || world!=level) return -1;
        int i=index(x,y,z);
        return stamps[i]==epoch && xs[i]==x && ys[i]==y && zs[i]==z ? lights[i] : -1;
    }
    public void put(Object level,int x,int y,int z,int value) {
        if (!particles || level==null) return;
        if (world==null) world=level;
        if (world!=level) return;
        int i=index(x,y,z);
        xs[i]=x; ys[i]=y; zs[i]=z; lights[i]=value; stamps[i]=epoch;
    }
    public void frame() { measuring=true; }
    public void finish() {
        measuring=false;
        if (font!=null) { Arrays.fill(keys,null); font=null; }
    }
    public boolean measures(String s) {
        return measuring && s!=null && s.length()>=1 && s.length()<=128;
    }
    public int width(Object renderer,String s) {
        if (renderer!=font) return -1;
        int i=s.hashCode()&127;
        return s.equals(keys[i]) ? widths[i] : -1;
    }
    public void store(Object renderer,String s,int value) {
        if (!measuring) return;
        if (font==null) font=renderer;
        if (font!=renderer) return;
        int i=s.hashCode()&127;
        keys[i]=s; widths[i]=value;
    }
}
