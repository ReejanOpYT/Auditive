package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lb7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public lb7(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lb7)) {
            return false;
        }
        lb7 lb7Var = (lb7) obj;
        long j = lb7Var.a;
        int i = vn0.h;
        return hi7.a(this.a, j) && hi7.a(this.b, lb7Var.b) && hi7.a(this.c, lb7Var.c) && hi7.a(this.d, lb7Var.d) && hi7.a(this.e, lb7Var.e) && hi7.a(this.f, lb7Var.f);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.f) + gn4.c(gn4.c(gn4.c(gn4.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }
}
