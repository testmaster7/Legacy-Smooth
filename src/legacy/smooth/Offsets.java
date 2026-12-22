package legacy.smooth;

import static net.minecraft.class_4540.method_22372;

/** Neighboring block positions use the same eight noise offsets inside a biome cell. */
public final class Offsets {
    private final long[] seeds=new long[256];
    private final int[] x=new int[256],y=new int[256],z=new int[256];
    private final boolean[] valid=new boolean[256];
    private final double[] a=new double[256],b=new double[256],c=new double[256];

    private static double fraction(long n){
        return (((n>>24)&1023L)/1024.0-0.5)*0.9;
    }
    public double distance(long seed,int i,int j,int k,double u,double v,double w){
        int p=(i&7)|((k&7)<<3)|((j&3)<<6);
        if(!valid[p] || seeds[p]!=seed || x[p]!=i || y[p]!=j || z[p]!=k){
            long n=seed;
            for(int r=0;r<2;r++)n=method_22372(method_22372(method_22372(n,i),j),k);
            a[p]=fraction(n);
            b[p]=fraction(n=method_22372(n,seed));
            c[p]=fraction(method_22372(n,seed));
            seeds[p]=seed;x[p]=i;y[p]=j;z[p]=k;valid[p]=true;
        }
        double ax=u+a[p],ay=v+b[p],az=w+c[p];
        return az*az+ay*ay+ax*ax;
    }
}
