package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qm1 extends le4 implements uf7, qh3 {
    public qm1 i;
    public qm1 m;
    public long n;

    @Override // defpackage.qh3, defpackage.h24
    public final void a(long j) {
        this.n = j;
    }

    @Override // defpackage.uf7
    public final Object h() {
        return yr1.t;
    }

    public final boolean j0() {
        qm1 qm1Var = this.i;
        if (qm1Var != null) {
            return qm1Var.j0();
        }
        qm1 qm1Var2 = this.m;
        if (qm1Var2 != null) {
            return qm1Var2.j0();
        }
        return false;
    }

    public final void k0() {
        qm1 qm1Var = this.m;
        if (qm1Var != null) {
            qm1Var.k0();
            return;
        }
        qm1 qm1Var2 = this.i;
        if (qm1Var2 != null) {
            qm1Var2.k0();
        }
    }

    public final void l0() {
        qm1 qm1Var = this.m;
        if (qm1Var != null) {
            qm1Var.l0();
        }
        qm1 qm1Var2 = this.i;
        if (qm1Var2 != null) {
            qm1Var2.l0();
        }
        this.i = null;
    }

    public final void m0(c81 c81Var) {
        uf7 uf7Var;
        qm1 qm1Var;
        qm1 qm1Var2 = this.i;
        if (qm1Var2 == null || !fd1.r(qm1Var2, pd1.L(c81Var))) {
            if (getNode().isAttached()) {
                at5 at5Var = new at5();
                dk6.s(this, new pm1(at5Var, this, c81Var));
                uf7Var = (uf7) at5Var.i;
            } else {
                uf7Var = null;
            }
            qm1Var = (qm1) uf7Var;
        } else {
            qm1Var = qm1Var2;
        }
        if (qm1Var != null && qm1Var2 == null) {
            qm1Var.k0();
            qm1Var.m0(c81Var);
            qm1 qm1Var3 = this.m;
            if (qm1Var3 != null) {
                qm1Var3.l0();
            }
        } else if (qm1Var == null && qm1Var2 != null) {
            qm1 qm1Var4 = this.m;
            if (qm1Var4 != null) {
                qm1Var4.k0();
                qm1Var4.m0(c81Var);
            }
            qm1Var2.l0();
        } else if (!ua3.m(qm1Var, qm1Var2)) {
            if (qm1Var != null) {
                qm1Var.k0();
                qm1Var.m0(c81Var);
            }
            if (qm1Var2 != null) {
                qm1Var2.l0();
            }
        } else if (qm1Var != null) {
            qm1Var.m0(c81Var);
        } else {
            qm1 qm1Var5 = this.m;
            if (qm1Var5 != null) {
                qm1Var5.m0(c81Var);
            }
        }
        this.i = qm1Var;
    }

    public final void n0() {
        qm1 qm1Var = this.m;
        if (qm1Var != null) {
            qm1Var.n0();
            return;
        }
        qm1 qm1Var2 = this.i;
        if (qm1Var2 != null) {
            qm1Var2.n0();
        }
    }

    @Override // defpackage.le4
    public final void onDetach() {
        this.m = null;
        this.i = null;
    }
}
