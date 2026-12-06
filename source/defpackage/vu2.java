package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vu2 extends le4 implements uf7, qh5, ut0 {
    public mm1 i;
    public fh m;
    public boolean n;

    public vu2(fh fhVar, mm1 mm1Var) {
        this.i = mm1Var;
        this.m = fhVar;
    }

    @Override // defpackage.qh5
    public final long j() {
        if (this.i == null) {
            return ob7.a;
        }
        jc1 jc1Var = nb1.J(this).J;
        int i = ob7.b;
        return pk6.j(jc1Var.mo10roundToPx0680j_4(10.0f), jc1Var.mo10roundToPx0680j_4(40.0f), jc1Var.mo10roundToPx0680j_4(10.0f), jc1Var.mo10roundToPx0680j_4(40.0f));
    }

    public final void j0() {
        fh fhVar;
        at5 at5Var = new at5();
        dk6.q(this, new l32(at5Var));
        vu2 vu2Var = (vu2) at5Var.i;
        if (vu2Var == null || (fhVar = vu2Var.m) == null) {
            fhVar = this.m;
        }
        k0(fhVar);
    }

    public void k0(lh5 lh5Var) {
        mh5 mh5Var = (mh5) f18.k(this, au0.w);
        if (mh5Var != null) {
            ((wd) mh5Var).a = lh5Var;
        }
    }

    public final void l0() {
        vs5 vs5Var = new vs5();
        vs5Var.i = true;
        dk6.s(this, new om1(vs5Var));
        if (vs5Var.i) {
            j0();
        }
    }

    public boolean m0(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    public final void n0() {
        if (this.n) {
            this.n = false;
            if (isAttached()) {
                at5 at5Var = new at5();
                dk6.q(this, new kd(at5Var, (byte) 2));
                vu2 vu2Var = (vu2) at5Var.i;
                if (vu2Var != null) {
                    vu2Var.j0();
                } else {
                    k0(null);
                }
            }
        }
    }

    @Override // defpackage.le4
    public final void onDetach() {
        n0();
    }

    @Override // defpackage.qh5
    public final void p(gh5 gh5Var, hh5 hh5Var, long j) {
        if (hh5Var == hh5.m) {
            List list = gh5Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (m0(((nh5) list.get(i)).i)) {
                    int i2 = gh5Var.f;
                    if (i2 == 4) {
                        this.n = true;
                        l0();
                        return;
                    } else {
                        if (i2 == 5) {
                            n0();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.qh5
    public final void w() {
        n0();
    }
}
