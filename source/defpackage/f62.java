package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f62 extends le4 implements ci3 {
    public he1 i;
    public float m;

    @Override // defpackage.ci3
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final e24 mo20measure3p2s80s(f24 f24Var, z14 z14Var, long j) {
        int iJ;
        int iH;
        int iG;
        int i;
        if (!dw0.d(j) || this.i == he1.i) {
            iJ = dw0.j(j);
            iH = dw0.h(j);
        } else {
            int iRound = Math.round(dw0.h(j) * this.m);
            int iJ2 = dw0.j(j);
            iJ = dw0.h(j);
            if (iRound < iJ2) {
                iRound = iJ2;
            }
            if (iRound <= iJ) {
                iJ = iRound;
            }
            iH = iJ;
        }
        if (!dw0.c(j) || this.i == he1.m) {
            int i2 = dw0.i(j);
            int iG2 = dw0.g(j);
            iG = i2;
            i = iG2;
        } else {
            int iRound2 = Math.round(dw0.g(j) * this.m);
            int i3 = dw0.i(j);
            iG = dw0.g(j);
            if (iRound2 < i3) {
                iRound2 = i3;
            }
            if (iRound2 <= iG) {
                iG = iRound2;
            }
            i = iG;
        }
        a75 a75VarT = z14Var.t(fw0.a(iJ, iH, iG, i));
        return f24Var.y(a75VarT.i, a75VarT.m, qt1.i, new rd(a75VarT, (byte) 5));
    }
}
