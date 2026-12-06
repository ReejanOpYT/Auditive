package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lq7 implements kq7 {
    public final l02 a;
    public final ae7 b;
    public final bs1 c;
    public final pc2 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public lq7(l02 l02Var, ae7 ae7Var, bs1 bs1Var, String str, int i) throws c45 {
        this.a = l02Var;
        this.b = ae7Var;
        this.c = bs1Var;
        int i2 = bs1Var.b;
        int i3 = bs1Var.c;
        int i4 = (bs1Var.e * i2) / 8;
        int i5 = bs1Var.d;
        if (i5 != i4) {
            throw c45.a(null, "Expected block size: " + i4 + "; got: " + i5);
        }
        int i6 = i3 * i4;
        int i7 = i6 * 8;
        int iMax = Math.max(i4, i6 / 10);
        this.e = iMax;
        oc2 oc2Var = new oc2();
        oc2Var.k = str;
        oc2Var.f = i7;
        oc2Var.g = i7;
        oc2Var.l = iMax;
        oc2Var.x = i2;
        oc2Var.y = i3;
        oc2Var.z = i;
        this.d = new pc2(oc2Var);
    }

    @Override // defpackage.kq7
    public final void a(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // defpackage.kq7
    public final boolean b(k02 k02Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int iC = this.b.c(k02Var, (int) Math.min(i2 - i, j2), true);
            if (iC == -1) {
                j2 = 0;
            } else {
                this.g += iC;
                j2 -= (long) iC;
            }
        }
        bs1 bs1Var = this.c;
        int i3 = bs1Var.d;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = bs1Var.c;
            int i5 = nl7.a;
            long jR = j3 + nl7.R(j4, 1000000L, j5, RoundingMode.FLOOR);
            int i6 = i4 * i3;
            int i7 = this.g - i6;
            this.b.a(jR, 1, i6, i7, null);
            this.h += (long) i4;
            this.g = i7;
        }
        return j2 <= 0;
    }

    @Override // defpackage.kq7
    public final void c(int i, long j) {
        this.a.H(new nq7(this.c, 1, i, j));
        this.b.d(this.d);
    }
}
