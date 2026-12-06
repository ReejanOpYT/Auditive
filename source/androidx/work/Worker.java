package androidx.work;

import android.content.Context;
import defpackage.cq3;
import defpackage.kc6;
import defpackage.xd;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {
    public kc6 q;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.ListenableWorker
    public final kc6 d() {
        this.q = new kc6();
        this.m.d.execute(new xd((Object) this, (byte) 20));
        return this.q;
    }

    public abstract cq3 h();
}
