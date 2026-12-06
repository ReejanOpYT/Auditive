package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import com.metrolist.innertubex.sabr.SabrMediaStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zl implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ bm m;

    public /* synthetic */ zl(bm bmVar, byte b) {
        this.i = b;
        this.m = bmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        byte b2 = 1;
        bm bmVar = this.m;
        switch (b) {
            case 0:
                break;
            default:
                bmVar.c = true;
                return;
        }
        while (bmVar.d) {
            bmVar.c = false;
            long jUptimeMillis = SystemClock.uptimeMillis();
            bmVar.b.post(new zl(bmVar, b2));
            long j = SabrMediaStream.RETRY_MAX_DELAY_MS + jUptimeMillis;
            while (bmVar.d && !bmVar.c && SystemClock.uptimeMillis() < j) {
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException unused) {
                    return;
                }
            }
            if (bmVar.d && !bmVar.c) {
                try {
                    ed1 ed1Var = bmVar.a;
                    Long lValueOf = Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis);
                    StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                    stackTrace.getClass();
                    ed1Var.invoke(lValueOf, stackTrace);
                } catch (Throwable unused2) {
                }
            }
            Thread.sleep(1000L);
        }
    }
}
