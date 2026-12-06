package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nq7 implements b76 {
    public final bs1 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public nq7(bs1 bs1Var, int i, long j, long j2) {
        this.a = bs1Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) bs1Var.d);
        this.d = j3;
        this.e = a(j3);
    }

    public final long a(long j) {
        long j2 = j * ((long) this.b);
        long j3 = this.a.c;
        int i = nl7.a;
        return nl7.R(j2, 1000000L, j3, RoundingMode.FLOOR);
    }

    @Override // defpackage.b76
    public final boolean e() {
        return true;
    }

    @Override // defpackage.b76
    public final a76 h(long j) {
        bs1 bs1Var = this.a;
        long j2 = (((long) bs1Var.c) * j) / (((long) this.b) * 1000000);
        long j3 = this.d - 1;
        long jK = nl7.k(j2, 0L, j3);
        int i = bs1Var.d;
        long j4 = this.c;
        long jA = a(jK);
        d76 d76Var = new d76(jA, (((long) i) * jK) + j4);
        if (jA >= j || jK == j3) {
            return new a76(d76Var, d76Var);
        }
        long j5 = jK + 1;
        return new a76(d76Var, new d76(a(j5), (((long) i) * j5) + j4));
    }

    @Override // defpackage.b76
    public final long i() {
        return this.e;
    }
}
