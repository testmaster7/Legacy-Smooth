package legacy.smooth;

import java.lang.invoke.*;
import java.nio.ByteOrder;

public final class Longs {
    private static final VarHandle BE=MethodHandles.byteArrayViewVarHandle(long[].class,ByteOrder.BIG_ENDIAN);
    public static void read(byte[] src,int offset,long[] out) {
        for(int i=0;i<out.length;i++)out[i]=(long)BE.get(src,offset+(i<<3));
    }
}
