package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z54 extends t74 {
    public final String a;
    public final y54 b;

    public z54(String str, y54 y54Var) {
        this.a = str;
        this.b = y54Var;
    }

    @Override // defpackage.t74
    public final void f(int i) {
        y54 y54Var;
        String str = this.a;
        if (str == null || (y54Var = this.b) == null) {
            return;
        }
        y54Var.q(i, str);
    }

    @Override // defpackage.t74
    public final void i(int i) {
        y54 y54Var;
        String str = this.a;
        if (str == null || (y54Var = this.b) == null) {
            return;
        }
        y54Var.r(i, str);
    }
}
