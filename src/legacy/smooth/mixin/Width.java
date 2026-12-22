package legacy.smooth.mixin;

import legacy.smooth.Cache;
import org.spongepowered.asm.mixin.*;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

@Mixin(net.minecraft.class_327.class)
abstract class Width {
    @WrapMethod(method="method_1727")
    private int smooth$width(String text, Operation<Integer> original) {
        Cache c=Cache.LOCAL.get();
        if (!Cache.enabled || !legacy.smooth.Options.labels || !Cache.TEXT || !c.measures(text)) return original.call(text);
        int cached=c.width(this,text);
        if (cached!=-1) return cached;
        int value=original.call(text);
        c.store(this,text,value);
        return value;
    }
}
