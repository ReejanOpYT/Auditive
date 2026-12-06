package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j25 {
    public pg i;
    public zn0 m;
    public float n = 1.0f;
    public th3 o = th3.i;

    public abstract void c(float f);

    public abstract void e(zn0 zn0Var);

    public void f(th3 th3Var) {
    }

    public final void g(mi3 mi3Var, long j, float f, zn0 zn0Var) {
        ef0 ef0Var = mi3Var.i;
        if (this.n != f) {
            c(f);
            this.n = f;
        }
        if (!ua3.m(this.m, zn0Var)) {
            e(zn0Var);
            this.m = zn0Var;
        }
        th3 layoutDirection = mi3Var.getLayoutDirection();
        if (this.o != layoutDirection) {
            f(layoutDirection);
            this.o = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ef0Var.mo153getSizeNHjbRc() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ef0Var.mo153getSizeNHjbRc() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((az5) ef0Var.m.m).K(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    i(mi3Var);
                }
            } finally {
                ((az5) ef0Var.m.m).K(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
            }
        }
    }

    public abstract long h();

    public abstract void i(mi3 mi3Var);
}
