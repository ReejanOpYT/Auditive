package defpackage;

import android.os.ConditionVariable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cm6 extends Thread {
    public final /* synthetic */ ConditionVariable i;
    public final /* synthetic */ dm6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm6(dm6 dm6Var, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.m = dm6Var;
        this.i = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.m) {
            this.i.open();
            this.m.g();
            this.m.b.getClass();
        }
    }
}
