package virtual;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
@Mixin(targets="net.minecraft.class_1041")
abstract class Virtual {
 @Redirect(method="<init>",at=@At(value="INVOKE",target="Lorg/lwjgl/glfw/GLFW;glfwWindowHint(II)V"))
 private static void hint(int key,int value){ org.lwjgl.glfw.GLFW.glfwWindowHint(key,key==0x22006?0:value); }
}
@Mixin(targets="net.minecraft.class_10865")
abstract class Window {
 @Redirect(method="<init>",at=@At(value="INVOKE",target="Lorg/lwjgl/glfw/GLFW;glfwSetWindowSizeLimits(JIIII)V"))
 private static void limits(long window,int x,int y,int a,int b){}
}
@Mixin(net.minecraft.class_310.class)
abstract class Scene {
 private static int frame;
 private static boolean started;
 private static long mark;
 @Inject(method="method_1523",at=@At("RETURN"))
 private void scene(boolean tick,org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) throws Exception{
  net.minecraft.class_310 c=(net.minecraft.class_310)(Object)this;
  if(mark==0){
   c.field_1690.method_42503().method_41748(5);
   c.field_1690.method_42510().method_41748(5);
  }
  if(mark++%100==0)System.out.println("SCREEN "+c.field_1755+" "+c.method_18506());
  if(c.method_18506()==null && c.field_1687!=null){
   if(frame==0 && c.field_1755==null && net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("modmenu")){
    var ctor=Class.forName("legacy.smooth.Menu$Panel").getDeclaredConstructor(net.minecraft.class_437.class);
    ctor.setAccessible(true);
    c.method_1507((net.minecraft.class_437)ctor.newInstance((Object)null));frame++;return;
   }
   if(frame==3){
    Class<?> panel=c.field_1755.getClass();
    var tuning=panel.getDeclaredField("tuning"); tuning.setAccessible(true); tuning.setBoolean(c.field_1755,true);
    var refresh=panel.getDeclaredMethod("refresh");refresh.setAccessible(true);refresh.invoke(c.field_1755);
    if(c.field_1755.method_25396().size()!=8)throw new AssertionError("Feature buttons");
    for(int i=0;i<7;i++){
     legacy.smooth.Options.toggle(i);
     new legacy.smooth.Options().onInitializeClient();
     if(legacy.smooth.Options.values()[i])throw new AssertionError("Persistence");
     legacy.smooth.Options.toggle(i);
    }
    System.out.println("OPTIONS PASS");
   }
   if(frame>0 && frame<=6){if(frame++==6){System.out.println("MENU PASS");c.method_1507(null);}return;}
   if(c.field_1755==null)probe.SceneCheck.tick(c);
  }
 }
}
