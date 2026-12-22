package legacy.smooth;

/** A seed and three full coordinates identify a nearest biome corner.
 * No references to a world, chunk or biome registry are kept here. */
public final class Cells {
    public final Offsets offsets=new Offsets();
    public static final ThreadLocal<Cells> LOCAL=ThreadLocal.withInitial(Cells::new);
    private final int[] xs=new int[1024],ys=new int[1024],zs=new int[1024];
    private final long[] seeds=new long[1024];
    private final byte[] ids=new byte[1024];
    public static int index(int x,int y,int z){return (x&31)|((z&31)<<5);}
    public int get(int i,long seed,int x,int y,int z){
        return xs[i]==x && ys[i]==y && zs[i]==z && seeds[i]==seed ? ids[i]-1 : -1;
    }
    public void save(int i,long seed,int x,int y,int z,int corner){
        xs[i]=x;ys[i]=y;zs[i]=z;seeds[i]=seed;ids[i]=(byte)(corner+1);
    }
}
