package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z35 {
    public final long a;
    public final long b;
    public final long c;

    public z35(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z35)) {
            return false;
        }
        z35 z35Var = (z35) obj;
        return this.a == z35Var.a && this.b == z35Var.b && this.c == z35Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + gn4.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = gn4.t(this.a, "ParsedContentRange(start=", ", endInclusive=");
        sbT.append(this.b);
        sbT.append(", total=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
