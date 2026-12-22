package legacy.smooth.mixin;
import legacy.smooth.*;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(net.minecraft.class_3940.class)
abstract class Rotation {
    // Kept private to one particle. Modded subclasses may store the rotation passed to them.
    @Unique private Quaternionf smooth$rotation;
    @Redirect(method="method_3074",at=@At(value="NEW",target="org/joml/Quaternionf"),require=0)
    private Quaternionf smooth$quaternion(){
        if(!Cache.enabled || !Options.rotation)return new Quaternionf();
        if(smooth$rotation!=null)return smooth$rotation.identity();
        if(!getClass().getName().startsWith("net.minecraft."))return new Quaternionf();
        return smooth$rotation=new Quaternionf();
    }
}
