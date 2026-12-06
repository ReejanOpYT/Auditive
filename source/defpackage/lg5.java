package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lg5 extends vc2 {
    public final /* synthetic */ byte n = 0;
    public final n90 o;

    public lg5(u97 u97Var) {
        super(u97Var);
        this.o = new t97();
    }

    @Override // defpackage.vc2, defpackage.u97
    public s97 f(int i, s97 s97Var, boolean z) {
        switch (this.n) {
            case 0:
                u97 u97Var = this.m;
                s97 s97VarF = u97Var.f(i, s97Var, z);
                if (u97Var.m(s97VarF.n, (t97) this.o, 0L).a()) {
                    s97VarF.i(s97Var.i, s97Var.m, s97Var.n, s97Var.o, s97Var.p, m6.q, true);
                } else {
                    s97VarF.q = true;
                }
                return s97VarF;
            default:
                return super.f(i, s97Var, z);
        }
    }

    @Override // defpackage.vc2, defpackage.u97
    public t97 m(int i, t97 t97Var, long j) {
        switch (this.n) {
            case 1:
                super.m(i, t97Var, j);
                e54 e54Var = (e54) this.o;
                t97Var.n = e54Var;
                y44 y44Var = e54Var.m;
                t97Var.m = y44Var != null ? y44Var.s : null;
                return t97Var;
            default:
                return super.m(i, t97Var, j);
        }
    }

    public lg5(u97 u97Var, e54 e54Var) {
        super(u97Var);
        this.o = e54Var;
    }
}
