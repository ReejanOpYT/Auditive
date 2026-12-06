package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class i86 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;

    public i86(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i86)) {
            return false;
        }
        i86 i86Var = (i86) obj;
        long j = i86Var.a;
        int i = vn0.h;
        return hi7.a(this.a, j) && hi7.a(this.b, i86Var.b) && hi7.a(this.c, i86Var.c) && hi7.a(this.d, i86Var.d) && hi7.a(this.e, i86Var.e) && hi7.a(this.f, i86Var.f) && hi7.a(this.g, i86Var.g) && hi7.a(this.h, i86Var.h) && hi7.a(this.i, i86Var.i) && hi7.a(this.j, i86Var.j) && hi7.a(this.k, i86Var.k) && hi7.a(this.l, i86Var.l) && hi7.a(this.m, i86Var.m);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.m) + gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l);
    }
}
