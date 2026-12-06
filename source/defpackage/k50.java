package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k50 {
    public final v13 a;
    public final kz4 b;
    public final y96 c;
    public final px1 d;

    public k50(v13 v13Var, kz4 kz4Var, y96 y96Var, px1 px1Var) {
        this.a = v13Var;
        this.b = kz4Var;
        this.c = y96Var;
        this.d = px1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(dy0 dy0Var) throws Throwable {
        j50 j50Var;
        y96 y96Var;
        Throwable th;
        Object obj;
        if (dy0Var instanceof j50) {
            j50Var = (j50) dy0Var;
            int i = j50Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                j50Var.p = i - Integer.MIN_VALUE;
            } else {
                j50Var = new j50(this, dy0Var);
            }
        } else {
            j50Var = new j50(this, dy0Var);
        }
        Object obj2 = j50Var.n;
        int i2 = j50Var.p;
        cy0 cy0Var = null;
        vz0 vz0Var = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(obj2);
                j50Var.i = this;
                y96Var = this.c;
                j50Var.m = y96Var;
                j50Var.p = 1;
                if (y96Var.a(j50Var) != vz0Var) {
                }
                return vz0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = (u96) j50Var.i;
                try {
                    mt.R(obj2);
                    j51 j51Var = (j51) obj2;
                    ((x96) obj).d();
                    return j51Var;
                } catch (Throwable th2) {
                    th = th2;
                    ((x96) obj).d();
                    throw th;
                }
            }
            y96 y96Var2 = j50Var.m;
            k50 k50Var = (k50) j50Var.i;
            mt.R(obj2);
            y96Var = y96Var2;
            this = k50Var;
            ch chVar = new ch(this, (byte) 8);
            j50Var.i = y96Var;
            j50Var.m = null;
            j50Var.p = 2;
            Object objX0 = ua3.x0(mt1.i, new vp(chVar, cy0Var, (byte) 10), j50Var);
            if (objX0 != vz0Var) {
                y96 y96Var3 = y96Var;
                obj2 = objX0;
                obj = y96Var3;
                j51 j51Var2 = (j51) obj2;
                ((x96) obj).d();
                return j51Var2;
            }
            return vz0Var;
        } catch (Throwable th3) {
            y96 y96Var4 = y96Var;
            th = th3;
            obj = y96Var4;
            ((x96) obj).d();
            throw th;
        }
    }
}
