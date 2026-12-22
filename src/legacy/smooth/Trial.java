package legacy.smooth;

import java.util.Arrays;
import java.util.Locale;

/** Local frame histogram and aggregate counters. No endpoint, player ID or log files. */
public final class Trial {
    private static final int[] bins=new int[10001];
    public static final String[] results={"—","—"};
    public static boolean recording;
    private static long last,total;
    private static int frames,slot;
    public static final String[] details={"",""};
    private static int previous,count;
    private static long pingSum,differences,gcStart;
    private static long gcMillis(){
        long time=0;
        for(var bean:java.lang.management.ManagementFactory.getGarbageCollectorMXBeans())
            time+=Math.max(0,bean.getCollectionTime());
        return time;
    }
    public static void ping(int millis){
        if(!recording || last==0 || millis<0)return;
        if(count>0)differences+=Math.abs((long)millis-previous);
        previous=millis;
        count++;
        pingSum+=millis;
    }
    public static void start(boolean enabled) {
        Arrays.fill(bins,0);
        slot=enabled?1:0;
        last=total=frames=0;
        count=0;pingSum=differences=0;
        gcStart=gcMillis();
        recording=true;
    }
    public static void sample(boolean playing,long now) {
        if(!recording)return;
        if(!playing){last=0;return;}
        if(last!=0){
            long dt=now-last;
            total+=dt;
            frames++;
            bins[(int)Math.min(10000,(dt+50000)/100000)]++;
            if(total>=30_000_000_000L){
                recording=false;
                String ping=count==0?"—":Math.round((double)pingSum/count)+" ms";
                String change=count<2?"—":Math.round((double)differences/(count-1))+" ms";
                details[slot]="GC "+(gcMillis()-gcStart)+" ms   Tab "+ping+"   Δ "+change+"   n="+count;
                results[slot]=String.format(Locale.ROOT,"%.0f FPS    p95 %.1f ms    p99 %.1f ms",
                    frames*1e9/total,percentile(95),percentile(99));
            }
        }
        last=now;
    }
    private static double percentile(int p){
        long sum=0;
        for(int i=0;i<bins.length;i++){
            sum+=bins[i];
            if(sum*100>=(long)frames*p)return i/10.0;
        }
        return 1000;
    }
}
