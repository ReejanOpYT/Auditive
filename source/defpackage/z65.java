package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z65 implements jc1 {
    public boolean i;

    public static void h(z65 z65Var, a75 a75Var, long j) {
        z65Var.d(a75Var);
        a75Var.k0(c83.d(j, a75Var.p), 0.0f, null);
    }

    public static void j(z65 z65Var, a75 a75Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (z65Var.b() == th3.i || z65Var.c() == 0) {
            z65Var.d(a75Var);
            a75Var.k0(c83.d(j, a75Var.p), 0.0f, null);
        } else {
            int iC = (z65Var.c() - a75Var.i) - ((int) (j >> 32));
            z65Var.d(a75Var);
            a75Var.k0(c83.d((((long) iC) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), a75Var.p), 0.0f, null);
        }
    }

    public static void m(z65 z65Var, a75 a75Var, int i, int i2) {
        bq4 bq4Var = b75.a;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (z65Var.b() == th3.i || z65Var.c() == 0) {
            z65Var.d(a75Var);
            a75Var.k0(c83.d(j, a75Var.p), 0.0f, bq4Var);
        } else {
            int iC = (z65Var.c() - a75Var.i) - ((int) (j >> 32));
            z65Var.d(a75Var);
            a75Var.k0(c83.d((((long) iC) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), a75Var.p), 0.0f, bq4Var);
        }
    }

    public static void n(z65 z65Var, a75 a75Var, long j) {
        bq4 bq4Var = b75.a;
        if (z65Var.b() == th3.i || z65Var.c() == 0) {
            z65Var.d(a75Var);
            a75Var.k0(c83.d(j, a75Var.p), 0.0f, bq4Var);
        } else {
            int iC = (z65Var.c() - a75Var.i) - ((int) (j >> 32));
            z65Var.d(a75Var);
            a75Var.k0(c83.d((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) iC) << 32), a75Var.p), 0.0f, bq4Var);
        }
    }

    public static void p(z65 z65Var, a75 a75Var, int i, int i2, sf2 sf2Var, int i3) {
        if ((i3 & 8) != 0) {
            sf2Var = b75.a;
        }
        z65Var.d(a75Var);
        a75Var.k0(c83.d((((long) i2) & 4294967295L) | (((long) i) << 32), a75Var.p), 0.0f, sf2Var);
    }

    public static void q(z65 z65Var, a75 a75Var, long j, sf2 sf2Var, int i) {
        if ((i & 4) != 0) {
            sf2Var = b75.a;
        }
        z65Var.d(a75Var);
        a75Var.k0(c83.d(j, a75Var.p), 0.0f, sf2Var);
    }

    public float a(ru2 ru2Var) {
        return Float.NaN;
    }

    public abstract th3 b();

    public abstract int c();

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(a75 a75Var) {
        if (a75Var instanceof yf4) {
            ((yf4) a75Var).C(this.i);
        }
    }

    public final void e(a75 a75Var, int i, int i2, float f) {
        d(a75Var);
        a75Var.k0(c83.d((((long) i2) & 4294967295L) | (((long) i) << 32), a75Var.p), f, null);
    }
}
