package legacy.smooth;

import com.terraformersmc.modmenu.api.*;
import net.minecraft.*;

public final class Menu implements ModMenuApi {
    public ConfigScreenFactory<?> getModConfigScreenFactory(){return Panel::new;}

    private static final class Panel extends class_437 {
        private final class_437 parent;
        private boolean tuning;
        private static final String[][] features={
            {"Optimizations","Particle collisions","Particle rotation","Text and item counts","Particle light","Biome sampling","Visibility checks","Chunk data"},
            {"Optimizaciones","Colisión de partículas","Giro de partículas","Texto y cantidades","Luz de partículas","Biomas","Visibilidad","Datos de chunks"},
            {"Optimisations","Collisions de particules","Rotation des particules","Texte et quantités","Lumière des particules","Biomes","Visibilité","Données de chunks"},
            {"Optimierungen","Partikelkollisionen","Partikeldrehung","Text und Anzahl","Partikellicht","Biome","Sichtbarkeit","Chunkdaten"},
            {"最適化","パーティクルの衝突","パーティクルの回転","文字と個数","パーティクルの光","バイオーム","可視判定","チャンクデータ"},
            {"Оптимизация","Столкновения частиц","Вращение частиц","Текст и количество","Освещение частиц","Биомы","Видимость","Данные чанков"}
        };
        private static final String[][] labels={
            {"English","Session","On","Off","Measure 30 seconds","Recording • resume game","Done"},
            {"Español","Sesión","Sí","No","Medir 30 segundos","Midiendo • vuelve al juego","Listo"},
            {"Français","Session","Avec","Sans","Mesurer 30 secondes","Mesure • reprendre le jeu","Terminé"},
            {"Deutsch","Sitzung","Ein","Aus","30 Sekunden messen","Messung • weiterspielen","Fertig"},
            {"日本語","セッション","オン","オフ","30秒間計測","計測中 • ゲームに戻る","完了"},
            {"Русский","Сеанс","Вкл","Выкл","Замерить 30 секунд","Замер • вернитесь в игру","Готово"}
        };
        Panel(class_437 parent){super(class_2561.method_43470("Legacy Smooth"));this.parent=parent;}
        private void button(int y,String label,Runnable action){
            method_37063(class_4185.method_46430(class_2561.method_43470(label),b->action.run())
                .method_46434(field_22789/2-110,y,220,20).method_46431());
        }
        private void refresh(){Panel next=new Panel(parent);next.tuning=tuning;field_22787.method_1507(next);}
        @Override protected void method_25426(){
            String[] l=labels[Options.language];
            int y=field_22790/2;
            String[] names=features[Options.language];
            if(tuning){
                boolean[] flags=Options.values();
                for(int i=0;i<flags.length;i++){
                    final int index=i;
                    button(y-80+21*i,names[i+1]+"  ·  "+l[flags[i]?2:3],()->{
                        Trial.recording=false;Options.toggle(index);refresh();
                    });
                }
                button(y+71,l[6],this::method_25419);
                return;
            }
            button(y-76,l[1]+"  ·  "+l[Cache.enabled?2:3],()->{
                Trial.recording=false; Cache.enabled=!Cache.enabled;refresh();
            });
            button(y-53,l[Trial.recording?5:4],()->{
                if(Trial.recording){Trial.recording=false;refresh();}
                else{Trial.start(Cache.enabled);field_22787.method_1507(null);}
            });
            button(y+22,names[0],()->{tuning=true;refresh();});
            button(y+45,"A / 文    "+l[0],()->{Options.language=(Options.language+1)%labels.length;Options.save();refresh();});
            button(y+68,l[6],this::method_25419);
        }
        @Override public void method_25419(){if(tuning){tuning=false;refresh();return;}field_22787.method_1507(parent);}
        @Override public void method_25394(class_332 g,int x,int y,float delta){
            super.method_25394(g,x,y,delta);
            int cx=field_22789/2, cy=field_22790/2;
            g.method_25300(field_22793,"Legacy Smooth",cx,cy-94,0xffd5bbff);
            if(tuning)return;
            for(int i=0;i<2;i++){g.method_25300(field_22793,labels[Options.language][3-i]+"   "+Trial.results[i],
                cx,cy-28+i*24,i==0?0xffdddddd:0xffd5bbff);
                g.method_25300(field_22793,Trial.details[i],cx,cy-17+i*24,0xffbcb7c6);
            }
        }
    }
}
