package legacy.smooth.mixin;

import legacy.smooth.Cache;
import org.spongepowered.asm.mixin.*;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_638;
import net.minecraft.class_3532;

@Mixin(net.minecraft.class_703.class)
abstract class Light {
    @Shadow @Final protected class_638 field_3851;
    @Shadow protected double field_3874, field_3854, field_3871;

    @WrapMethod(method="method_3068")
    private int smooth$light(float delta, Operation<Integer> original) {
        Cache c=Cache.LOCAL.get();
        if (!Cache.enabled || !legacy.smooth.Options.light || !Cache.LIGHT || !c.active()) return original.call(delta);
        int x=class_3532.method_15357(field_3874);
        int y=class_3532.method_15357(field_3854);
        int z=class_3532.method_15357(field_3871);
        int cached=c.light(field_3851,x,y,z);
        if (cached!=-1) return cached;
        int value=original.call(delta);
        c.put(field_3851,x,y,z,value);
        return value;
    }
}
