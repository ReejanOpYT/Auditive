package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g83 {
    public static final g83 e = new g83(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public g83(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final long a() {
        return (((long) ((b() / 2) + this.b)) & 4294967295L) | (((long) ((d() / 2) + this.a)) << 32);
    }

    public final int b() {
        return this.d - this.b;
    }

    public final long c() {
        return (((long) this.a) << 32) | (((long) this.b) & 4294967295L);
    }

    public final int d() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g83)) {
            return false;
        }
        g83 g83Var = (g83) obj;
        return this.a == g83Var.a && this.b == g83Var.b && this.c == g83Var.c && this.d == g83Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + g21.c(this.c, g21.c(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = g21.r(this.a, this.b, "IntRect.fromLTRB(", ", ", ", ");
        sbR.append(this.c);
        sbR.append(", ");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
