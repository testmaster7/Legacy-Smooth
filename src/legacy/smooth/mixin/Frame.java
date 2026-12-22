package legacy.smooth.mixin;

import legacy.smooth.Cache;
import org.spongepowered.asm.mixin.*;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_9779;

@Mixin(net.minecraft.class_757.class)
abstract class Frame {
    @WrapMethod(method="method_3192")
    private void smooth$frame(class_9779 clock, boolean tick, Operation<Void> original) {
        if (legacy.smooth.Trial.recording) {
            var client=net.minecraft.class_310.method_1551();
            legacy.smooth.Trial.sample(client.field_1687!=null && client.field_1755==null,System.nanoTime());
        }
        Cache c=Cache.LOCAL.get();
        c.frame();
        try { original.call(clock,tick); }
        finally { c.finish(); }
    }
}
