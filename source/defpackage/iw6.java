package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iw6 extends sb1 implements qh5, q92, ia2 {
    public qf2 n;
    public boolean o;
    public final az6 p;

    public iw6(qf2 qf2Var) {
        this.n = qf2Var;
        of ofVar = new of(this, (byte) 7);
        gh5 gh5Var = wy6.a;
        az6 az6Var = new az6(null, null, null, ofVar);
        j0(az6Var);
        this.p = az6Var;
    }

    @Override // defpackage.qh5
    public final long j() {
        mm1 mm1Var = u14.U;
        jc1 jc1Var = nb1.J(this).J;
        mm1Var.getClass();
        int i = ob7.b;
        return pk6.j(jc1Var.mo10roundToPx0680j_4(10.0f), jc1Var.mo10roundToPx0680j_4(40.0f), jc1Var.mo10roundToPx0680j_4(10.0f), jc1Var.mo10roundToPx0680j_4(40.0f));
    }

    @Override // defpackage.qh5
    public final void p(gh5 gh5Var, hh5 hh5Var, long j) {
        this.p.p(gh5Var, hh5Var, j);
    }

    @Override // defpackage.q92
    public final void s(ka2 ka2Var) {
        this.o = ka2Var.b();
    }

    @Override // defpackage.qh5
    public final void w() {
        this.p.w();
    }
}
