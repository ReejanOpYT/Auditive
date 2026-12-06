package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a97 {
    public final int a;
    public final c10 b;
    public final r c;
    public a97 d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ b97 h;

    public a97(b97 b97Var, int i, c10 c10Var, r rVar) {
        this.h = b97Var;
        this.a = i;
        this.b = c10Var;
        this.c = rVar;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        iu5 iu5Var;
        iu5 iu5Var2;
        long j5 = this.h.f;
        c10 c10Var = this.b;
        kt4 kt4VarH = nb1.H(c10Var, 2);
        ki3 ki3VarJ = nb1.J(c10Var);
        boolean zK = ki3VarJ.K();
        gt4 gt4Var = ki3VarJ.Q;
        if (zK) {
            if (gt4Var.d != kt4VarH) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
                long j6 = kt4VarH.n;
                kt4 kt4Var = gt4Var.d;
                kt4Var.getClass();
                long jR = ac1.R(kt4Var.L(kt4VarH, jFloatToRawIntBits));
                iu5Var = new iu5(jR, (4294967295L & ((long) (((int) (jR & 4294967295L)) + ((int) (j6 & 4294967295L))))) | (((long) (((int) (jR >> 32)) + ((int) (j6 >> 32)))) << 32), j3, j4, j5, fArr, c10Var);
            } else {
                iu5Var = new iu5(j, j2, j3, j4, j5, fArr, c10Var);
            }
            iu5Var2 = iu5Var;
        } else {
            iu5Var2 = null;
        }
        if (iu5Var2 == null) {
            return;
        }
        this.c.invoke(iu5Var2);
    }

    public final void b() {
        b97 b97Var = this.h;
        pl4 pl4Var = b97Var.a;
        int i = this.a;
        a97 a97Var = (a97) pl4Var.g(i);
        if (a97Var != null) {
            if (a97Var == this) {
                a97 a97Var2 = this.d;
                this.d = null;
                if (a97Var2 != null) {
                    int iD = pl4Var.d(i);
                    Object[] objArr = pl4Var.c;
                    Object obj = objArr[iD];
                    pl4Var.b[iD] = i;
                    objArr[iD] = a97Var2;
                    return;
                }
                ki3 ki3VarJ = nb1.J(this.b.getNode());
                if (ki3VarJ.J()) {
                    vr5 rectManager = ((ae) ni3.a(ki3VarJ)).getRectManager();
                    rectManager.getClass();
                    if (ki3VarJ.r != -4) {
                        ie2 ie2Var = rectManager.c;
                        int iD2 = rectManager.d(ki3VarJ);
                        long[] jArr = (long[]) ie2Var.n;
                        int i2 = iD2 + 2;
                        jArr[i2] = jArr[i2] & 8070450532247928831L;
                        return;
                    }
                    return;
                }
                return;
            }
            int iD3 = pl4Var.d(i);
            Object[] objArr2 = pl4Var.c;
            Object obj2 = objArr2[iD3];
            pl4Var.b[iD3] = i;
            objArr2[iD3] = a97Var;
            while (true) {
                a97 a97Var3 = a97Var.d;
                if (a97Var3 == null) {
                    break;
                }
                if (a97Var3 == this) {
                    a97Var.d = this.d;
                    this.d = null;
                    return;
                }
                a97Var = a97Var3;
            }
        }
        a97 a97Var4 = b97Var.b;
        if (a97Var4 == this) {
            b97Var.b = a97Var4.d;
            this.d = null;
            return;
        }
        a97 a97Var5 = a97Var4 != null ? a97Var4.d : null;
        while (true) {
            a97 a97Var6 = a97Var4;
            a97Var4 = a97Var5;
            if (a97Var4 == null) {
                return;
            }
            if (a97Var4 == this) {
                if (a97Var6 != null) {
                    a97Var6.d = a97Var4.d;
                }
                this.d = null;
                return;
            }
            a97Var5 = a97Var4.d;
        }
    }
}
