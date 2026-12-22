package legacy.smooth.mixin;

import io.netty.buffer.ByteBuf;
import legacy.smooth.Cache;
import net.minecraft.class_2540;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2540.class)
abstract class ChunkRead {
    // Decode an existing fixed-size payload. Leave framing and all validation to vanilla.
    @Inject(method="method_68088",at=@At("HEAD"),cancellable=true)
    private static void smooth$read(ByteBuf b,long[] out,CallbackInfoReturnable<long[]> ci) {
        if (!Cache.enabled || !legacy.smooth.Options.read || out==null || out.length<128 || out.length>b.readableBytes()/8
                || !b.hasArray() || b.order()!=java.nio.ByteOrder.BIG_ENDIAN) return;
        int bytes=out.length*8;
        legacy.smooth.Longs.read(b.array(),b.arrayOffset()+b.readerIndex(),out);
        b.skipBytes(bytes);
        ci.setReturnValue(out);
    }
}
