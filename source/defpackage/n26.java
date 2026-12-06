package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n26 {
    public final float a;
    public final long b;
    public final l62 c;

    public n26(float f, long j, l62 l62Var) {
        this.a = f;
        this.b = j;
        this.c = l62Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n26)) {
            return false;
        }
        n26 n26Var = (n26) obj;
        return Float.compare(this.a, n26Var.a) == 0 && ve7.a(this.b, n26Var.b) && ua3.m(this.c, n26Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = ve7.c;
        return this.c.hashCode() + gn4.c(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ve7.b(this.b) + ", animationSpec=" + this.c + ")";
    }
}
