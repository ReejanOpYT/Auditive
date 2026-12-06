package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r67 {
    public final q67 a;
    public sh3 b = null;
    public sh3 c;

    public r67(q67 q67Var, sh3 sh3Var) {
        this.a = q67Var;
        this.c = sh3Var;
    }

    public final long a(long j) {
        tr5 tr5VarP;
        sh3 sh3Var = this.b;
        tr5 tr5Var = tr5.e;
        if (sh3Var != null) {
            if (sh3Var.g()) {
                sh3 sh3Var2 = this.c;
                tr5VarP = sh3Var2 != null ? sh3Var2.P(sh3Var, true) : null;
            } else {
                tr5VarP = tr5Var;
            }
            if (tr5VarP != null) {
                tr5Var = tr5VarP;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = tr5Var.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = tr5Var.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = tr5Var.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = tr5Var.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        q67 q67Var = this.a;
        int iE = q67Var.b.e(fIntBitsToFloat);
        int i = (int) (jD >> 32);
        return Float.intBitsToFloat(i) >= q67Var.e(iE) && Float.intBitsToFloat(i) <= q67Var.f(iE);
    }

    public final long d(long j) {
        sh3 sh3Var;
        sh3 sh3Var2 = this.b;
        if (sh3Var2 != null) {
            if (!sh3Var2.g()) {
                sh3Var2 = null;
            }
            if (sh3Var2 != null && (sh3Var = this.c) != null) {
                sh3 sh3Var3 = sh3Var.g() ? sh3Var : null;
                if (sh3Var3 != null) {
                    return sh3Var2.J(sh3Var3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        sh3 sh3Var;
        sh3 sh3Var2 = this.b;
        if (sh3Var2 != null) {
            if (!sh3Var2.g()) {
                sh3Var2 = null;
            }
            if (sh3Var2 != null && (sh3Var = this.c) != null) {
                sh3 sh3Var3 = sh3Var.g() ? sh3Var : null;
                if (sh3Var3 != null) {
                    return sh3Var3.J(sh3Var2, j);
                }
            }
        }
        return j;
    }
}
