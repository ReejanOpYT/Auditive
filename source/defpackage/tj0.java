package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tj0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public tj0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof tj0)) {
            return false;
        }
        tj0 tj0Var = (tj0) obj;
        long j = tj0Var.a;
        int i = vn0.h;
        return hi7.a(this.a, j) && hi7.a(this.b, tj0Var.b) && hi7.a(this.c, tj0Var.c) && hi7.a(this.d, tj0Var.d) && hi7.a(this.e, tj0Var.e) && hi7.a(this.f, tj0Var.f) && hi7.a(this.g, tj0Var.g) && hi7.a(this.h, tj0Var.h);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.h) + gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }
}
