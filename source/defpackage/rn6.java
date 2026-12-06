package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rn6 {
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

    public rn6(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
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
    }

    public final long a(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.b : this.d;
        }
        return z2 ? this.g : this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof rn6)) {
            return false;
        }
        rn6 rn6Var = (rn6) obj;
        long j = rn6Var.a;
        int i = vn0.h;
        return hi7.a(this.a, j) && hi7.a(this.b, rn6Var.b) && hi7.a(this.c, rn6Var.c) && hi7.a(this.d, rn6Var.d) && hi7.a(this.e, rn6Var.e) && hi7.a(this.f, rn6Var.f) && hi7.a(this.g, rn6Var.g) && hi7.a(this.h, rn6Var.h) && hi7.a(this.i, rn6Var.i) && hi7.a(this.j, rn6Var.j);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.j) + gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(gn4.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }
}
