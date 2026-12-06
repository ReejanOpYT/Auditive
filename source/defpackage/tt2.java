package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tt2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final String e;

    public tt2(long j, long j2, long j3, long j4, String str) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = str;
    }

    public static tt2 a(tt2 tt2Var, long j) {
        long j2 = tt2Var.b;
        long j3 = tt2Var.c;
        long j4 = tt2Var.d;
        String str = tt2Var.e;
        tt2Var.getClass();
        return new tt2(j, j2, j3, j4, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt2)) {
            return false;
        }
        tt2 tt2Var = (tt2) obj;
        return this.a == tt2Var.a && this.b == tt2Var.b && this.c == tt2Var.c && this.d == tt2Var.d && ua3.m(this.e, tt2Var.e);
    }

    public final int hashCode() {
        int iC = gn4.c(gn4.c(gn4.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = gn4.t(this.a, "HomeStats(scrobbles=", ", trackCount=");
        sbT.append(this.b);
        oj5.A(sbT, ", artistCount=", this.c, ", albumCount=");
        sbT.append(this.d);
        sbT.append(", avatarUrl=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
