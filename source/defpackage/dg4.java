package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dg4 {
    public final long a;
    public final long b;
    public final boolean c;

    public dg4(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final dg4 a(dg4 dg4Var) {
        return new dg4(pv4.e(this.a, dg4Var.a), Math.max(this.b, dg4Var.b), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg4)) {
            return false;
        }
        dg4 dg4Var = (dg4) obj;
        return pv4.b(this.a, dg4Var.a) && this.b == dg4Var.b && this.c == dg4Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + gn4.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = g21.t("MouseWheelScrollDelta(value=", pv4.g(this.a), ", timeMillis=", this.b);
        sbT.append(", shouldApplyImmediately=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
