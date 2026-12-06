package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b91 implements bw4 {
    public final aw4 i;
    public final long m;
    public final long n;
    public final hv6 o;
    public byte p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;

    public b91(hv6 hv6Var, long j, long j2, long j3, long j4, boolean z) {
        l5.f(j >= 0 && j2 > j);
        this.o = hv6Var;
        this.m = j;
        this.n = j2;
        if (j3 == j2 - j || z) {
            this.q = j4;
            this.p = (byte) 4;
        } else {
            this.p = (byte) 0;
        }
        this.i = new aw4();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
    @Override // defpackage.bw4
    public final long e(k02 k02Var) throws IOException {
        long j;
        long jK;
        byte b = this.p;
        long j2 = this.n;
        aw4 aw4Var = this.i;
        if (b == 0) {
            long position = k02Var.getPosition();
            this.r = position;
            this.p = (byte) 1;
            long j3 = j2 - 65307;
            if (j3 > position) {
                return j3;
            }
        } else if (b != 1) {
            if (b == 2) {
                if (this.t == this.u) {
                    jK = -1;
                } else {
                    long position2 = k02Var.getPosition();
                    if (aw4Var.b(k02Var, this.u)) {
                        aw4Var.a(k02Var, false);
                        k02Var.p();
                        long j4 = this.s;
                        long j5 = aw4Var.b;
                        long j6 = j4 - j5;
                        j = 2;
                        int i = aw4Var.d + aw4Var.e;
                        if (0 > j6 || j6 >= 72000) {
                            if (j6 < 0) {
                                this.u = position2;
                                this.w = j5;
                            } else {
                                this.t = k02Var.getPosition() + ((long) i);
                                this.v = aw4Var.b;
                            }
                            long j7 = this.u;
                            long j8 = this.t;
                            if (j7 - j8 < 100000) {
                                this.u = j8;
                                jK = j8;
                            } else {
                                long position3 = k02Var.getPosition() - (((long) i) * (j6 <= 0 ? 2L : 1L));
                                long j9 = this.u;
                                long j10 = this.t;
                                jK = nl7.k((((j9 - j10) * j6) / (this.w - this.v)) + position3, j10, j9 - 1);
                            }
                        } else {
                            jK = -1;
                        }
                    } else {
                        jK = this.t;
                        if (jK == position2) {
                            gc2.k("No ogg page can be found.");
                            return 0L;
                        }
                    }
                    if (jK != -1) {
                        return jK;
                    }
                    this.p = (byte) 3;
                }
                j = 2;
                if (jK != -1) {
                    return jK;
                }
                this.p = (byte) 3;
            } else {
                if (b != 3) {
                    if (b == 4) {
                        return -1L;
                    }
                    lo0.i();
                    return 0L;
                }
                j = 2;
            }
            while (true) {
                aw4Var.b(k02Var, -1L);
                aw4Var.a(k02Var, false);
                if (aw4Var.b > this.s) {
                    k02Var.p();
                    this.p = (byte) 4;
                    return -(this.v + j);
                }
                k02Var.q(aw4Var.d + aw4Var.e);
                this.t = k02Var.getPosition();
                this.v = aw4Var.b;
            }
        }
        aw4Var.a = (short) 0;
        aw4Var.b = 0L;
        aw4Var.c = (short) 0;
        aw4Var.d = 0;
        aw4Var.e = 0;
        if (!aw4Var.b(k02Var, -1L)) {
            throw new EOFException();
        }
        aw4Var.a(k02Var, false);
        k02Var.q(aw4Var.d + aw4Var.e);
        long j11 = aw4Var.b;
        while ((aw4Var.a & 4) != 4 && aw4Var.b(k02Var, -1L) && k02Var.getPosition() < j2 && aw4Var.a(k02Var, true)) {
            try {
                k02Var.q(aw4Var.d + aw4Var.e);
                j11 = aw4Var.b;
            } catch (EOFException unused) {
            }
        }
        this.q = j11;
        this.p = (byte) 4;
        return this.r;
    }

    @Override // defpackage.bw4
    public final b76 f() {
        if (this.q != 0) {
            return new a91(this);
        }
        return null;
    }

    @Override // defpackage.bw4
    public final void g(long j) {
        this.s = nl7.k(j, 0L, this.q - 1);
        this.p = (byte) 2;
        this.t = this.m;
        this.u = this.n;
        this.v = 0L;
        this.w = this.q;
    }
}
