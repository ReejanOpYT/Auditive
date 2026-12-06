package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ti7 extends nz0 {
    public static final ti7 n = new ti7();

    @Override // defpackage.nz0
    public final void e0(lz0 lz0Var, Runnable runnable) {
        tv7 tv7Var = (tv7) lz0Var.T(tv7.n);
        if (tv7Var != null) {
            tv7Var.m = true;
        } else {
            ed0.h("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.nz0
    public final nz0 h0(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.nz0
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
