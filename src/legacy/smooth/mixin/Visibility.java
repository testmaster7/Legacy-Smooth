package legacy.smooth.mixin;

import legacy.smooth.Cache;
import net.minecraft.class_4604;
import org.joml.FrustumIntersection;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(class_4604.class)
abstract class Visibility {
    @Shadow @Final private FrustumIntersection field_40823;
    @Shadow private double field_20995,field_20996,field_20997;
    @Shadow private int method_23089(double a,double b,double c,double d,double e,double f){throw new AssertionError();}
    // Only the boolean caller treats INSIDE and INTERSECT identically.
    @Redirect(method="method_23093",at=@At(value="INVOKE",target="Lnet/minecraft/class_4604;method_23089(DDDDDD)I"),require=0)
    private int smooth$visible(class_4604 self,double a,double b,double c,double d,double e,double f) {
        if (!Cache.enabled || !legacy.smooth.Options.visibility) return method_23089(a,b,c,d,e,f);
        return field_40823.testAab((float)(a-field_20995),(float)(b-field_20996),(float)(c-field_20997),
            (float)(d-field_20995),(float)(e-field_20996),(float)(f-field_20997)) ?
            FrustumIntersection.INTERSECT : FrustumIntersection.PLANE_NX;
    }
}
