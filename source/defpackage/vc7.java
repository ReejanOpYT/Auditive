package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vc7 {
    public final long a;
    public final boolean b;
    public final int c;
    public final int d;

    public vc7(int i, long j, int i2, boolean z) {
        this.a = j;
        this.b = z;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vc7)) {
            return false;
        }
        vc7 vc7Var = (vc7) obj;
        return this.a == vc7Var.a && this.b == vc7Var.b && this.c == vc7Var.c && this.d == vc7Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + g21.c(this.c, gn4.e(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "DashFetchResult(bytesWritten=" + this.a + ", stoppedEarly=" + this.b + ", completedSegments=" + this.c + ", expectedSegments=" + this.d + ")";
    }
}
