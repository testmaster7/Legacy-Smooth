package legacy.smooth;

import java.nio.file.*;
import java.io.*;
import java.util.Properties;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class Options implements ClientModInitializer {
    public static volatile boolean air=true,rotation=true,labels=true,light=true,biome=true,visibility=true,read=true;
    public static int language;
    private static final String[] names={"particleAir","rotation","text","light","biomes","visibility","arrayReads"};
    private static Path file;
    public static boolean[] values(){return new boolean[]{air,rotation,labels,light,biome,visibility,read};}
    private static void apply(boolean[] v){
        air=v[0];rotation=v[1];labels=v[2];light=v[3];biome=v[4];visibility=v[5];read=v[6];
    }
    public static void toggle(int i){
        boolean[] v=values();v[i]=!v[i];apply(v);save();
    }
    public static void save(){
        if(file==null)return;
        Properties p=new Properties();
        boolean[] v=values();
        for(int i=0;i<v.length;i++)p.setProperty(names[i],Boolean.toString(v[i]));
        p.setProperty("language",Integer.toString(language));
        try{
            Path tmp=Files.createTempFile(file.getParent(),"legacy-smooth",".tmp");
            try(OutputStream stream=Files.newOutputStream(tmp)){p.store(stream,"Legacy Smooth 3");}
            Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING);
        }catch(IOException e){System.err.println("[Legacy Smooth] Cannot save options: "+e);}
    }
    @Override public void onInitializeClient(){
        file=FabricLoader.getInstance().getConfigDir().resolve("legacy-smooth.properties");
        if(!Files.isRegularFile(file))return;
        try(InputStream stream=Files.newInputStream(file)){
            Properties p=new Properties();p.load(stream);
            boolean[] v=values();
            for(int i=0;i<v.length;i++)v[i]=!"false".equalsIgnoreCase(p.getProperty(names[i]));
            language=Math.clamp(Integer.parseInt(p.getProperty("language","0")),0,5);
            apply(v);
        }catch(IOException|IllegalArgumentException e){System.err.println("[Legacy Smooth] Ignored invalid settings: "+e);}
    }
}
