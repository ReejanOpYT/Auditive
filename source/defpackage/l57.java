package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l57 {
    public static final pb4 g = vf1.F(new o96((byte) 10), new gk6(22));
    public final n35 a;
    public final n35 b = new n35(0.0f);
    public final o35 c = new o35(0);
    public tr5 d = tr5.e;
    public long e = b77.b;
    public final r35 f;

    public l57(pz4 pz4Var, float f) {
        this.a = new n35(f);
        this.f = new r35(pz4Var, y06.G);
    }

    public final void a(pz4 pz4Var, tr5 tr5Var, int i, int i2) {
        float f;
        float f2 = i2 - i;
        this.b.l(f2);
        float f3 = tr5Var.a;
        float f4 = tr5Var.b;
        tr5 tr5Var2 = this.d;
        float f5 = tr5Var2.a;
        n35 n35Var = this.a;
        if (f3 != f5 || f4 != tr5Var2.b) {
            boolean z = pz4Var == pz4.i;
            if (z) {
                f3 = f4;
            }
            float f6 = z ? tr5Var.d : tr5Var.c;
            float fK = n35Var.k();
            float f7 = i;
            float f8 = fK + f7;
            if (f6 <= f8 && (f3 >= fK || f6 - f3 <= f7)) {
                f = (f3 >= fK || f6 - f3 > f7) ? 0.0f : f3 - fK;
            } else {
                f = f6 - f8;
            }
            n35Var.l(n35Var.k() + f);
            this.d = tr5Var;
        }
        n35Var.l(zc1.l(n35Var.k(), 0.0f, f2));
        this.c.l(i);
    }
}
