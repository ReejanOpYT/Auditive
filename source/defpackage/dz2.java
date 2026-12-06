package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dz2 implements da6 {
    public final int a;
    public final nw2 b;
    public int c;
    public pw2 d;

    public dz2(int i, nw2 nw2Var) {
        this.a = i;
        this.b = nw2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.da6
    public final Object a(ky2 ky2Var, dy0 dy0Var) {
        cz2 cz2Var;
        if (dy0Var instanceof cz2) {
            cz2Var = (cz2) dy0Var;
            int i = cz2Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cz2Var.n = i - Integer.MIN_VALUE;
            } else {
                cz2Var = new cz2(this, dy0Var);
            }
        } else {
            cz2Var = new cz2(this, dy0Var);
        }
        Object objA = cz2Var.i;
        int i2 = cz2Var.n;
        if (i2 == 0) {
            mt.R(objA);
            pw2 pw2Var = this.d;
            if (pw2Var != null) {
                oe.j(pw2Var, null);
            }
            int i3 = this.c;
            int i4 = this.a;
            if (i3 >= i4) {
                throw new xl0(gn4.m(i4, "Max send count ", " exceeded. Consider increasing the property maxSendCount if more is required."), (byte) 6);
            }
            this.c = i3 + 1;
            dy2 dy2Var = this.b.q;
            Object obj = ky2Var.d;
            cz2Var.n = 1;
            objA = dy2Var.a(ky2Var, obj, cz2Var);
            vz0 vz0Var = vz0.i;
            if (objA == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objA);
        }
        pw2 pw2Var2 = objA instanceof pw2 ? (pw2) objA : null;
        if (pw2Var2 != null) {
            this.d = pw2Var2;
            return pw2Var2;
        }
        lo0.m(objA, "Failed to execute send pipeline. Expected [HttpClientCall], but received ");
        return null;
    }
}
