package legacy.smooth.mixin;

import legacy.smooth.Air;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_638.class)
abstract class Invalidation {
    @Inject(method="method_30092",at=@At("HEAD"))
    private void smooth$invalidate(CallbackInfoReturnable<Boolean> ci){
        Air.invalidate();
    }
}
