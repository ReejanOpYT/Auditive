package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ht6 implements cy0, wz0 {
    public final ai0 i;
    public final lz0 m;

    public ht6(ai0 ai0Var, lz0 lz0Var) {
        this.i = ai0Var;
        this.m = lz0Var;
    }

    @Override // defpackage.wz0
    public final wz0 getCallerFrame() {
        return this.i;
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        return this.m;
    }

    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        this.i.resumeWith(obj);
    }
}
