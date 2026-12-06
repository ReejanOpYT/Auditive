package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vk6 extends x2 {
    public long a;
    public me0 b;

    @Override // defpackage.x2
    public final boolean a(w2 w2Var) {
        uk6 uk6Var = (uk6) w2Var;
        if (this.a >= 0) {
            return false;
        }
        long j = uk6Var.t;
        if (j < uk6Var.u) {
            uk6Var.u = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.x2
    public final cy0[] b(w2 w2Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((uk6) w2Var).v(j);
    }
}
