package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r90 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public r90(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final r90 a(long j, long j2, long j3, long j4) {
        return new r90(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof r90)) {
            return false;
        }
        r90 r90Var = (r90) obj;
        long j = r90Var.a;
        int i = vn0.h;
        return hi7.a(this.a, j) && hi7.a(this.b, r90Var.b) && hi7.a(this.c, r90Var.c) && hi7.a(this.d, r90Var.d);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.d) + gn4.c(gn4.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
