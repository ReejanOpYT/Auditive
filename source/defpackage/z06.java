package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z06 implements mu5 {
    public z16 i;
    public d16 m;
    public String n;
    public Object o;
    public Object[] p;
    public c16 q;
    public final pi3 r = new pi3(this, 21);

    public z06(z16 z16Var, d16 d16Var, String str, Object obj, Object[] objArr) {
        this.i = z16Var;
        this.m = d16Var;
        this.n = str;
        this.o = obj;
        this.p = objArr;
    }

    @Override // defpackage.mu5
    public final void a() {
        c16 c16Var = this.q;
        if (c16Var != null) {
            ((q84) c16Var).S();
        }
    }

    @Override // defpackage.mu5
    public final void b() {
        c16 c16Var = this.q;
        if (c16Var != null) {
            ((q84) c16Var).S();
        }
    }

    public final void c() {
        String strS;
        d16 d16Var = this.m;
        c16 c16Var = this.q;
        if (c16Var != null) {
            b54.d(c16Var, ") is not null", "entry(");
            return;
        }
        if (d16Var != null) {
            pi3 pi3Var = this.r;
            Object objB = pi3Var.b();
            if (objB == null || d16Var.c(objB)) {
                this.q = d16Var.a(this.n, pi3Var);
                return;
            }
            if (objB instanceof gq6) {
                gq6 gq6Var = (gq6) objB;
                if (gq6Var.e() == y06.B || gq6Var.e() == y06.G || gq6Var.e() == fc8.A) {
                    strS = "MutableState containing " + gq6Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strS = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strS = bc1.s(objB);
            }
            throw new IllegalArgumentException(strS);
        }
    }

    @Override // defpackage.mu5
    public final void d() {
        c();
    }
}
