package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class su extends le4 implements ci3 {
    public float i;

    public final long j0(long j, boolean z) {
        int iRound;
        int iG = dw0.g(j);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.i)) <= 0) {
            return 0L;
        }
        if (!z || l13.y(iRound, iG, j)) {
            return (((long) iRound) << 32) | (((long) iG) & 4294967295L);
        }
        return 0L;
    }

    public final long k0(long j, boolean z) {
        int iRound;
        int iH = dw0.h(j);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.i)) <= 0) {
            return 0L;
        }
        if (!z || l13.y(iH, iRound, j)) {
            return (((long) iH) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    public final long l0(long j, boolean z) {
        int i = dw0.i(j);
        int iRound = Math.round(i * this.i);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || l13.y(iRound, i, j)) {
            return (((long) iRound) << 32) | (((long) i) & 4294967295L);
        }
        return 0L;
    }

    public final long m0(long j, boolean z) {
        int iJ = dw0.j(j);
        int iRound = Math.round(iJ / this.i);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || l13.y(iJ, iRound, j)) {
            return (((long) iJ) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.ci3
    public final int maxIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.i) : la3Var.b(i);
    }

    @Override // defpackage.ci3
    public final int maxIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.i) : la3Var.r(i);
    }

    @Override // defpackage.ci3
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final e24 mo20measure3p2s80s(f24 f24Var, z14 z14Var, long j) {
        long jK0 = k0(j, true);
        if (j83.a(jK0, 0L)) {
            jK0 = j0(j, true);
            if (j83.a(jK0, 0L)) {
                jK0 = m0(j, true);
                if (j83.a(jK0, 0L)) {
                    jK0 = l0(j, true);
                    if (j83.a(jK0, 0L)) {
                        jK0 = k0(j, false);
                        if (j83.a(jK0, 0L)) {
                            jK0 = j0(j, false);
                            if (j83.a(jK0, 0L)) {
                                jK0 = m0(j, false);
                                if (j83.a(jK0, 0L)) {
                                    jK0 = l0(j, false);
                                    if (j83.a(jK0, 0L)) {
                                        jK0 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!j83.a(jK0, 0L)) {
            int i = (int) (jK0 >> 32);
            int i2 = (int) (4294967295L & jK0);
            if (!((i >= 0) & (i2 >= 0))) {
                e43.a("width and height must be >= 0");
            }
            j = fw0.h(i, i, i2, i2);
        }
        a75 a75VarT = z14Var.t(j);
        return f24Var.y(a75VarT.i, a75VarT.m, qt1.i, new rd(a75VarT, (byte) 1));
    }

    @Override // defpackage.ci3
    public final int minIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.i) : la3Var.c0(i);
    }

    @Override // defpackage.ci3
    public final int minIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.i) : la3Var.p(i);
    }
}
