package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cz5 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        ob1.g(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public cz5(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz5)) {
            return false;
        }
        cz5 cz5Var = (cz5) obj;
        return Float.compare(this.a, cz5Var.a) == 0 && Float.compare(this.b, cz5Var.b) == 0 && Float.compare(this.c, cz5Var.c) == 0 && Float.compare(this.d, cz5Var.d) == 0 && vx4.g0(this.e, cz5Var.e) && vx4.g0(this.f, cz5Var.f) && vx4.g0(this.g, cz5Var.g) && vx4.g0(this.h, cz5Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + gn4.c(gn4.c(gn4.c(g21.b(this.d, g21.b(this.c, g21.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String strQ = jb1.Q(this.a);
        String strQ2 = jb1.Q(this.b);
        String strQ3 = jb1.Q(this.c);
        String strQ4 = jb1.Q(this.d);
        StringBuilder sb = new StringBuilder();
        sb.append(strQ);
        sb.append(", ");
        sb.append(strQ2);
        sb.append(", ");
        sb.append(strQ3);
        String strO = oj5.o(sb, ", ", strQ4);
        long j = this.e;
        long j2 = this.f;
        boolean zG0 = vx4.g0(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (zG0 && vx4.g0(j2, j3) && vx4.g0(j3, j4)) {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
                return gn4.q("RoundRect(rect=", strO, ", radius=", jb1.Q(Float.intBitsToFloat(i)), ")");
            }
            String strQ5 = jb1.Q(Float.intBitsToFloat(i));
            return oj5.o(g21.u("RoundRect(rect=", strO, ", x=", strQ5, ", y="), jb1.Q(Float.intBitsToFloat(i2)), ")");
        }
        String strS0 = vx4.s0(j);
        String strS1 = vx4.s0(j2);
        String strS2 = vx4.s0(j3);
        String strS3 = vx4.s0(j4);
        StringBuilder sbU = g21.u("RoundRect(rect=", strO, ", topLeft=", strS0, ", topRight=");
        g21.x(sbU, strS1, ", bottomRight=", strS2, ", bottomLeft=");
        return oj5.o(sbU, strS3, ")");
    }
}
