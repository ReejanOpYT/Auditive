package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qz2 {
    public Long a = 0L;
    public Long b = 0L;
    public Long c = 0L;

    static {
        dt5.a(qz2.class);
        try {
            dt5.d(qz2.class);
        } catch (Throwable unused) {
        }
        if (wv6.f0("TimeoutConfiguration")) {
            ed0.j("Name can't be blank");
        }
    }

    public qz2() {
        c(null);
        b(null);
        d(null);
    }

    public static void a(Long l) {
        if (l == null || l.longValue() > 0) {
            return;
        }
        ed0.j("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
    }

    public final void b(Long l) {
        a(l);
        this.b = l;
    }

    public final void c(Long l) {
        a(l);
        this.a = l;
    }

    public final void d(Long l) {
        a(l);
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qz2.class != obj.getClass()) {
            return false;
        }
        qz2 qz2Var = (qz2) obj;
        return ua3.m(this.a, qz2Var.a) && ua3.m(this.b, qz2Var.b) && ua3.m(this.c, qz2Var.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l != null ? Long.hashCode(l.longValue()) : 0) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31;
        Long l3 = this.c;
        return iHashCode2 + (l3 != null ? Long.hashCode(l3.longValue()) : 0);
    }
}
