package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ez5 {
    public static final dz5 a = a(50);

    public static final dz5 a(int i) {
        t55 t55Var = new t55(i);
        return new dz5(t55Var, t55Var, t55Var, t55Var);
    }

    public static final dz5 b(float f) {
        im1 im1Var = new im1(f);
        return new dz5(im1Var, im1Var, im1Var, im1Var);
    }

    public static final dz5 c(float f, float f2, float f3, float f4) {
        return new dz5(new im1(f), new im1(f2), new im1(f3), new im1(f4));
    }

    public static dz5 d(float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        return c(f, f2, f3, (i & 8) == 0 ? 24.0f : 0.0f);
    }
}
