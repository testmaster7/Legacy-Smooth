package legacy.smooth.mixin;

import legacy.smooth.*;
import net.minecraft.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_4543.class)
abstract class Biomes {
    @Shadow @Final private long field_20641;
    @Shadow @Final private class_4543.class_4544 field_20640;
    @Inject(method="method_22393",at=@At("HEAD"),cancellable=true)
    private void smooth$cell(class_2338 pos,CallbackInfoReturnable<class_6880<class_1959>> ci) {
        if(!Cache.enabled || !legacy.smooth.Options.biome || !(field_20640 instanceof class_638))return;
        int x=pos.method_10263()-2,y=pos.method_10264()-2,z=pos.method_10260()-2;
        int qx=x>>2,qy=y>>2,qz=z>>2;
        Cells cells=Cells.LOCAL.get();
        int index=Cells.index(x,y,z);
        int corner=cells.get(index,field_20641,x,y,z);
        if(corner<0){
            double min=Double.POSITIVE_INFINITY;
            for(int i=0;i<8;i++){
                int a=i>>2,b=(i>>1)&1,c=i&1;
                double distance=cells.offsets.distance(field_20641,qx+a,qy+b,qz+c,(x&3)*0.25-a,(y&3)*0.25-b,(z&3)*0.25-c);
                if(distance<min){min=distance;corner=i;}
            }
            cells.save(index,field_20641,x,y,z,corner);
        }
        ci.setReturnValue(field_20640.method_16359(qx+(corner>>2),qy+((corner>>1)&1),qz+(corner&1)));
    }
}
