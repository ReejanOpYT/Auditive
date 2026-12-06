package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f15 implements d15 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public f15(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            a43.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.d15
    public final float a() {
        return this.d;
    }

    @Override // defpackage.d15
    public final float b(th3 th3Var) {
        return th3Var == th3.i ? this.a : this.c;
    }

    @Override // defpackage.d15
    public final float c(th3 th3Var) {
        return th3Var == th3.i ? this.c : this.a;
    }

    @Override // defpackage.d15
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f15)) {
            return false;
        }
        f15 f15Var = (f15) obj;
        return hm1.b(this.a, f15Var.a) && hm1.b(this.b, f15Var.b) && hm1.b(this.c, f15Var.c) && hm1.b(this.d, f15Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + g21.b(this.c, g21.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strC = hm1.c(this.a);
        String strC2 = hm1.c(this.b);
        return g21.q(g21.u("PaddingValues(start=", strC, ", top=", strC2, ", end="), hm1.c(this.c), ", bottom=", hm1.c(this.d), ")");
    }
}
