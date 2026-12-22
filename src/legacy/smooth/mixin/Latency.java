package legacy.smooth.mixin;
import legacy.smooth.Trial;
import net.minecraft.class_310;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_640.class)
abstract class Latency {
    // Observe only the local player's tab-list updates, after vanilla stores them.
    @Inject(method="method_2970",at=@At("RETURN"))
    private void smooth$latency(int millis,CallbackInfo ci){
        if(!Trial.recording)return;
        class_310 client=class_310.method_1551();
        if(client==null || client.method_1496())return;
        if(((class_640)(Object)this).method_2966().id().equals(client.method_1548().method_44717()))
            Trial.ping(millis);
    }
}
