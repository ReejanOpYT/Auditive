package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bj6 {
    public static final bj6 d = new bj6(0.0f, l13.c(4278190080L), 0);
    public final long a;
    public final long b;
    public final float c;

    public bj6(float f, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj6)) {
            return false;
        }
        bj6 bj6Var = (bj6) obj;
        long j = bj6Var.a;
        int i = vn0.h;
        return hi7.a(this.a, j) && pv4.b(this.b, bj6Var.b) && this.c == bj6Var.c;
    }

    public final int hashCode() {
        int i = vn0.h;
        return Float.hashCode(this.c) + gn4.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("Shadow(color=", vn0.i(this.a), ", offset=", pv4.g(this.b), ", blurRadius=");
        sbU.append(this.c);
        sbU.append(")");
        return sbU.toString();
    }
}
