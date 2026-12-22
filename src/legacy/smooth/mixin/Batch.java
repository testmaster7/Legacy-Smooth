package legacy.smooth.mixin;

import legacy.smooth.*;
import org.spongepowered.asm.mixin.*;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_11943;
import net.minecraft.class_4604;
import net.minecraft.class_4184;

@Mixin(net.minecraft.class_702.class)
abstract class Batch {
    @WrapMethod(method="method_3057")
    private void smooth$tick(Operation<Void> original){
        if(!Cache.enabled || !Options.air){original.call();return;}
        Air.begin();
        try{original.call();}finally{Air.end();}
    }
    @WrapMethod(method="method_74283")
    private void smooth$batch(class_11943 state, class_4604 view, class_4184 camera, float delta, Operation<Void> original) {
        Cache c=Cache.LOCAL.get();
        c.begin();
        try { original.call(state,view,camera,delta); }
        finally { c.end(); }
    }
}
