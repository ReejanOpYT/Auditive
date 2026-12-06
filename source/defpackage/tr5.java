package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tr5 {
    public static final tr5 e = new tr5(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public tr5(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.a) & (fIntBitsToFloat < this.c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.d);
    }

    public final long b() {
        float f = this.c;
        float f2 = this.a;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.d;
        float f5 = this.b;
        return (((long) Float.floatToRawIntBits(((f4 - f5) / 2.0f) + f5)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
    }

    public final long c() {
        float f = this.c - this.a;
        return (((long) Float.floatToRawIntBits(this.d - this.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final long d() {
        return (((long) Float.floatToRawIntBits(this.a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L);
    }

    public final tr5 e(tr5 tr5Var) {
        return new tr5(Math.max(this.a, tr5Var.a), Math.max(this.b, tr5Var.b), Math.min(this.c, tr5Var.c), Math.min(this.d, tr5Var.d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr5)) {
            return false;
        }
        tr5 tr5Var = (tr5) obj;
        return Float.compare(this.a, tr5Var.a) == 0 && Float.compare(this.b, tr5Var.b) == 0 && Float.compare(this.c, tr5Var.c) == 0 && Float.compare(this.d, tr5Var.d) == 0;
    }

    public final boolean f() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final boolean g(tr5 tr5Var) {
        return (this.a < tr5Var.c) & (tr5Var.a < this.c) & (this.b < tr5Var.d) & (tr5Var.b < this.d);
    }

    public final tr5 h(float f, float f2) {
        return new tr5(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + g21.b(this.c, g21.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final tr5 i(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new tr5(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        String strQ = jb1.Q(this.a);
        String strQ2 = jb1.Q(this.b);
        return g21.q(g21.u("Rect.fromLTRB(", strQ, ", ", strQ2, ", "), jb1.Q(this.c), ", ", jb1.Q(this.d), ")");
    }
}
