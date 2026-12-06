package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rq4 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    public rq4(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof rq4)) {
            return false;
        }
        rq4 rq4Var = (rq4) obj;
        long j = rq4Var.a;
        int i = vn0.h;
        return hi7.a(this.a, j) && hi7.a(this.d, rq4Var.d) && hi7.a(this.b, rq4Var.b) && hi7.a(this.e, rq4Var.e) && hi7.a(this.c, rq4Var.c) && hi7.a(this.f, rq4Var.f) && hi7.a(this.g, rq4Var.g);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.g) + gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(Long.hashCode(this.a) * 31, 31, this.d), 31, this.b), 31, this.e), 31, this.c), 31, this.f);
    }
}
