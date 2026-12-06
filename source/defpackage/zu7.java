package defpackage;

import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zu7 {
    public static final String e = pt3.g("WorkTimer");
    public final ScheduledExecutorService a;
    public final HashMap b;
    public final HashMap c;
    public final Object d;

    public zu7() {
        xu7 xu7Var = new xu7();
        xu7Var.a = 0;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new Object();
        this.a = Executors.newSingleThreadScheduledExecutor(xu7Var);
    }

    public final void a(String str, kb1 kb1Var) {
        synchronized (this.d) {
            pt3.e().b(e, "Starting timer for " + str, new Throwable[0]);
            b(str);
            yu7 yu7Var = new yu7(this, str);
            this.b.put(str, yu7Var);
            this.c.put(str, kb1Var);
            this.a.schedule(yu7Var, 600000L, TimeUnit.MILLISECONDS);
        }
    }

    public final void b(String str) {
        synchronized (this.d) {
            try {
                if (((yu7) this.b.remove(str)) != null) {
                    pt3.e().b(e, "Stopping timer for " + str, new Throwable[0]);
                    this.c.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
