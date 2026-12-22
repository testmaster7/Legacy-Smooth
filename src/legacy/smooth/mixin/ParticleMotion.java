package legacy.smooth.mixin;
import java.util.List;
import legacy.smooth.*;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(class_703.class)
abstract class ParticleMotion {
    @Redirect(method="method_3069",at=@At(value="INVOKE",target="Lnet/minecraft/class_1297;method_20736(Lnet/minecraft/class_1297;Lnet/minecraft/class_243;Lnet/minecraft/class_238;Lnet/minecraft/class_1937;Ljava/util/List;)Lnet/minecraft/class_243;"),require=0)
    private class_243 smooth$air(class_1297 entity,class_243 v,class_238 b,class_1937 level,List<class_265> other){
        if(Cache.enabled && Options.air && entity==null && other.isEmpty() && level instanceof class_638 w && Air.clear(w,b,v))return v;
        return class_1297.method_20736(entity,v,b,level,other);
    }
}
