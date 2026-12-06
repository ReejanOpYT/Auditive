package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tv1 {
    public final z31 a;
    public final ze1 b;

    public tv1(z31 z31Var) {
        z31Var.getClass();
        this.a = z31Var;
        this.b = new ze1(jb1.K(z31Var.getData(), "EqualizerPreferences"), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(lv1 lv1Var, dy0 dy0Var) {
        nv1 nv1Var;
        if (dy0Var instanceof nv1) {
            nv1Var = (nv1) dy0Var;
            int i = nv1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nv1Var.n = i - Integer.MIN_VALUE;
            } else {
                nv1Var = new nv1(this, dy0Var);
            }
        } else {
            nv1Var = new nv1(this, dy0Var);
        }
        Object obj = nv1Var.i;
        int i2 = nv1Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            os osVar = new os((Object) lv1Var, (Object) this, cy0Var, (byte) 3);
            nv1Var.n = 1;
            Object objP = ob1.p(this.a, osVar, nv1Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i, float f, dy0 dy0Var) {
        ov1 ov1Var;
        if (dy0Var instanceof ov1) {
            ov1Var = (ov1) dy0Var;
            int i2 = ov1Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ov1Var.n = i2 - Integer.MIN_VALUE;
            } else {
                ov1Var = new ov1(this, dy0Var);
            }
        } else {
            ov1Var = new ov1(this, dy0Var);
        }
        Object obj = ov1Var.i;
        int i3 = ov1Var.n;
        Unit unit = Unit.a;
        if (i3 != 0) {
            if (i3 == 1) {
                mt.R(obj);
                return unit;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        if (i >= 0 && i < 15) {
            pv1 pv1Var = new pv1(f, this, i, null);
            ov1Var.n = 1;
            Object objP = ob1.p(this.a, pv1Var, ov1Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(boolean z, dy0 dy0Var) {
        qv1 qv1Var;
        if (dy0Var instanceof qv1) {
            qv1Var = (qv1) dy0Var;
            int i = qv1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                qv1Var.n = i - Integer.MIN_VALUE;
            } else {
                qv1Var = new qv1(this, dy0Var);
            }
        } else {
            qv1Var = new qv1(this, dy0Var);
        }
        Object obj = qv1Var.i;
        int i2 = qv1Var.n;
        cy0 cy0Var = null;
        byte b = 1;
        if (i2 == 0) {
            mt.R(obj);
            we1 we1Var = new we1(z, cy0Var, b);
            qv1Var.n = 1;
            Object objP = ob1.p(this.a, we1Var, qv1Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }
}
