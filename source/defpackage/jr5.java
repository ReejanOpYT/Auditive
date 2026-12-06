package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jr5 {
    public tt0 a;
    public int b;
    public yg2 c;
    public gg2 d;
    public int e;
    public xl4 f;
    public jm4 g;

    public jr5(tt0 tt0Var) {
        this.a = tt0Var;
    }

    public final boolean a() {
        if (this.a != null) {
            yg2 yg2Var = this.c;
            if (yg2Var != null ? yg2Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final lb3 b(Object obj) {
        lb3 lb3VarS;
        tt0 tt0Var = this.a;
        return (tt0Var == null || (lb3VarS = tt0Var.s(this, obj)) == null) ? lb3.i : lb3VarS;
    }

    public final void c() {
        tt0 tt0Var = this.a;
        if (tt0Var != null) {
            tt0Var.z = true;
            tt0Var.E.H();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void d(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void e(gg2 gg2Var) {
        this.d = gg2Var;
    }
}
