package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bi0 extends yh0 {
    public final r72 o;

    public bi0(int i, v80 v80Var, lz0 lz0Var, r72 r72Var) {
        super(lz0Var, i, v80Var);
        this.o = r72Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075 A[RETURN] */
    @Override // defpackage.yh0, defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        Object objCollect;
        int i = this.m;
        vz0 vz0Var = vz0.i;
        if (i == -3) {
            lz0 context = cy0Var.getContext();
            Boolean bool = Boolean.FALSE;
            ds0 ds0Var = new ds0((byte) 26);
            lz0 lz0Var = this.i;
            lz0 lz0VarR = !((Boolean) lz0Var.C(bool, ds0Var)).booleanValue() ? context.R(lz0Var) : dr7.o(context, lz0Var, false);
            if (ua3.m(lz0VarR, context)) {
                Object objK = k(s72Var, cy0Var);
                if (objK == vz0Var) {
                    return objK;
                }
            } else {
                nn2 nn2Var = nn2.s;
                if (ua3.m(lz0VarR.T(nn2Var), context.T(nn2Var))) {
                    lz0 context2 = cy0Var.getContext();
                    if (!(s72Var instanceof ea6) && !(s72Var instanceof au4)) {
                        s72Var = new wk(s72Var, context2);
                    }
                    Object objG0 = fu4.g0(lz0VarR, s72Var, f18.G(lz0VarR), new s(this, null, (byte) 20), cy0Var);
                    if (objG0 == vz0Var) {
                        return objG0;
                    }
                } else {
                    objCollect = super.collect(s72Var, cy0Var);
                    if (objCollect == vz0Var) {
                        return objCollect;
                    }
                }
            }
        } else {
            objCollect = super.collect(s72Var, cy0Var);
            if (objCollect == vz0Var) {
                return objCollect;
            }
        }
        return Unit.a;
    }

    @Override // defpackage.yh0
    public final Object d(zk5 zk5Var, cy0 cy0Var) {
        Object objK = k(new ea6(zk5Var), cy0Var);
        return objK == vz0.i ? objK : Unit.a;
    }

    public Object k(s72 s72Var, cy0 cy0Var) {
        Object objCollect = this.o.collect(s72Var, cy0Var);
        return objCollect == vz0.i ? objCollect : Unit.a;
    }

    @Override // defpackage.yh0
    public final String toString() {
        return this.o + " -> " + super.toString();
    }
}
