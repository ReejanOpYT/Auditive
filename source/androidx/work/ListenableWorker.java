package androidx.work;

import android.content.Context;
import defpackage.ed0;
import defpackage.kc6;
import defpackage.zp3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {
    public final Context i;
    public final WorkerParameters m;
    public volatile boolean n;
    public boolean o;
    public boolean p;

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            ed0.j("Application Context is null");
            throw null;
        }
        if (workerParameters == null) {
            ed0.j("WorkerParameters is null");
            throw null;
        }
        this.i = context;
        this.m = workerParameters;
    }

    public zp3 a() {
        kc6 kc6Var = new kc6();
        kc6Var.j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return kc6Var;
    }

    public boolean b() {
        return this.p;
    }

    public void c() {
    }

    public abstract kc6 d();

    public final void g() {
        this.n = true;
        c();
    }
}
