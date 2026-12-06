package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pb extends tn1 {
    public cc G;
    public e72 H;
    public jc1 I;

    @Override // defpackage.tn1
    public final boolean B0() {
        return this.G.l.getValue() != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E0(float f, dy0 dy0Var) {
        mb mbVar;
        xs5 xs5Var;
        if (dy0Var instanceof mb) {
            mbVar = (mb) dy0Var;
            int i = mbVar.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                mbVar.o = i - Integer.MIN_VALUE;
            } else {
                mbVar = new mb(this, dy0Var);
            }
        } else {
            mbVar = new mb(this, dy0Var);
        }
        Object obj = mbVar.m;
        int i2 = mbVar.o;
        byte b = 1;
        if (i2 == 0) {
            mt.R(obj);
            boolean zC = this.G.c();
            cy0 cy0Var = null;
            Object obj2 = vz0.i;
            if (zC) {
                cc ccVar = this.G;
                mbVar.o = 1;
                if (!ccVar.c()) {
                    f43.a("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
                }
                Object value = ccVar.g.getValue();
                z61 z61VarB = ccVar.b();
                float fE = ccVar.e();
                sf2 sf2Var = ccVar.b;
                if (sf2Var == null) {
                    ua3.s0("positionalThreshold");
                    throw null;
                }
                ya yaVar = ccVar.c;
                if (yaVar == null) {
                    ua3.s0("velocityThreshold");
                    throw null;
                }
                Object objA = ua3.A(z61VarB, fE, f, sf2Var, yaVar);
                Object objK = ((Boolean) ccVar.a.invoke(objA)).booleanValue() ? ua3.k(ccVar, objA, f, mbVar) : ua3.k(ccVar, value, f, mbVar);
                if (objK != obj2) {
                    return objK;
                }
            } else {
                xs5 xs5Var2 = new xs5();
                xs5Var2.i = f;
                cc ccVar2 = this.G;
                ob obVar = new ob(this, xs5Var2, f, null);
                mbVar.i = xs5Var2;
                mbVar.o = 2;
                ym4 ym4Var = ccVar2.f;
                tb tbVar = new tb(ccVar2, obVar, cy0Var, b);
                ym4Var.getClass();
                Object objQ = oe.q(new iu(tm4.i, ym4Var, tbVar, cy0Var, (byte) 11), mbVar);
                if (objQ != obj2) {
                    objQ = Unit.a;
                }
                if (objQ != obj2) {
                    xs5Var = xs5Var2;
                }
            }
            return obj2;
        }
        if (i2 == 1) {
            mt.R(obj);
            return obj;
        }
        if (i2 != 2) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        xs5Var = mbVar.i;
        mt.R(obj);
        return new Float(xs5Var.i);
    }

    public final boolean F0() {
        return nb1.J(this).K == th3.m && this.n == pz4.m;
    }

    public final void G0() {
        dh7 dh7Var = wa.a;
        u2 u2Var = wa.b;
        jc1 jc1Var = nb1.J(this).J;
        this.I = jc1Var;
        cc ccVar = this.G;
        this.H = new qp6(new q84((Object) ccVar, (Object) u2Var, (Object) new ya(jc1Var, (byte) 0), (byte) 2), ua3.b, dh7Var);
    }

    @Override // defpackage.tn1
    public final Object n0(c6 c6Var, o9 o9Var) {
        cc ccVar = this.G;
        cy0 cy0Var = null;
        lb lbVar = new lb(c6Var, this, (cy0) null);
        ym4 ym4Var = ccVar.f;
        tb tbVar = new tb(ccVar, lbVar, cy0Var, (byte) 1);
        ym4Var.getClass();
        Object objQ = oe.q(new iu(tm4.i, ym4Var, tbVar, cy0Var, (byte) 11), o9Var);
        Unit unit = Unit.a;
        vz0 vz0Var = vz0.i;
        if (objQ != vz0Var) {
            objQ = unit;
        }
        return objQ == vz0Var ? objQ : unit;
    }

    @Override // defpackage.le4
    public final void onAttach() {
        G0();
    }

    @Override // defpackage.mb1, defpackage.qh5
    public final void onDensityChange() {
        w();
        if (isAttached()) {
            jc1 jc1Var = nb1.J(this).J;
            jc1 jc1Var2 = this.I;
            if (jc1Var2 == null || !jc1Var2.equals(jc1Var)) {
                this.I = jc1Var;
                G0();
            }
        }
    }
}
