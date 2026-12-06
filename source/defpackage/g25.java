package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g25 implements e72 {
    public final qp6 a;
    public final d91 b;

    public g25(qp6 qp6Var, d91 d91Var) {
        this.a = qp6Var;
        this.b = d91Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.e72
    public final Object a(l46 l46Var, float f, cy0 cy0Var) throws Throwable {
        f25 f25Var;
        d91 d91Var = this.b;
        v15 v15Var = d91Var.d;
        if (cy0Var instanceof f25) {
            f25Var = (f25) cy0Var;
            int i = f25Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                f25Var.n = i - Integer.MIN_VALUE;
            } else {
                f25Var = new f25(this, (dy0) cy0Var);
            }
        } else {
            f25Var = new f25(this, (dy0) cy0Var);
        }
        Object objC = f25Var.i;
        int i2 = f25Var.n;
        cy0 cy0Var2 = null;
        if (i2 == 0) {
            mt.R(objC);
            as1 as1Var = new as1(this, l46Var, (byte) 29);
            f25Var.n = 1;
            objC = this.a.c(l46Var, f, as1Var, f25Var);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objC);
        }
        float fFloatValue = ((Number) objC).floatValue();
        if (((n35) v15Var.o).k() != 0.0f && Math.abs(((n35) v15Var.o).k()) < 0.001d) {
            int iK = d91Var.k();
            if (d91Var.k.a()) {
                ua3.Y(((t15) d91Var.m.getValue()).s, null, null, new o15(d91Var, cy0Var2, (byte) 2), 3);
            }
            d91Var.s(0.0f, iK, false);
        } else {
            new Float(((n35) v15Var.o).k());
        }
        return new Float(fFloatValue);
    }
}
