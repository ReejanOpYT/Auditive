package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bx5 extends s20 {
    public bx5(cy0 cy0Var) {
        super(cy0Var);
        if (cy0Var == null || cy0Var.getContext() == mt1.i) {
            return;
        }
        ed0.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        return mt1.i;
    }
}
