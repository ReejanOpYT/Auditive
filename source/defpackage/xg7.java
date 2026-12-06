package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xg7 implements yg7 {
    public final String a;
    public final long b;
    public final long c;

    public xg7(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg7)) {
            return false;
        }
        xg7 xg7Var = (xg7) obj;
        return this.a.equals(xg7Var.a) && this.b == xg7Var.b && this.c == xg7Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + gn4.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = g21.t("Timed(text=", this.a, ", start=", this.b);
        sbT.append(", end=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
