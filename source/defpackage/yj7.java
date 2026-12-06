package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yj7 extends le4 implements ci3 {
    public float i;
    public float m;

    @Override // defpackage.ci3
    public final int maxIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        int iB = la3Var.b(i);
        int iMo10roundToPx0680j_4 = !Float.isNaN(this.m) ? ma3Var.mo10roundToPx0680j_4(this.m) : 0;
        return iB < iMo10roundToPx0680j_4 ? iMo10roundToPx0680j_4 : iB;
    }

    @Override // defpackage.ci3
    public final int maxIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        int iR = la3Var.r(i);
        int iMo10roundToPx0680j_4 = !Float.isNaN(this.i) ? ma3Var.mo10roundToPx0680j_4(this.i) : 0;
        return iR < iMo10roundToPx0680j_4 ? iMo10roundToPx0680j_4 : iR;
    }

    @Override // defpackage.ci3
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final e24 mo20measure3p2s80s(f24 f24Var, z14 z14Var, long j) {
        int iJ;
        int i;
        if (Float.isNaN(this.i) || dw0.j(j) != 0) {
            iJ = dw0.j(j);
        } else {
            int iMo10roundToPx0680j_4 = f24Var.mo10roundToPx0680j_4(this.i);
            iJ = dw0.h(j);
            if (iMo10roundToPx0680j_4 < 0) {
                iMo10roundToPx0680j_4 = 0;
            }
            if (iMo10roundToPx0680j_4 <= iJ) {
                iJ = iMo10roundToPx0680j_4;
            }
        }
        int iH = dw0.h(j);
        if (Float.isNaN(this.m) || dw0.i(j) != 0) {
            i = dw0.i(j);
        } else {
            int iMo10roundToPx0680j_5 = f24Var.mo10roundToPx0680j_4(this.m);
            i = dw0.g(j);
            int i2 = iMo10roundToPx0680j_5 >= 0 ? iMo10roundToPx0680j_5 : 0;
            if (i2 <= i) {
                i = i2;
            }
        }
        a75 a75VarT = z14Var.t(fw0.a(iJ, iH, i, dw0.g(j)));
        return f24Var.y(a75VarT.i, a75VarT.m, qt1.i, new rd(a75VarT, (byte) 20));
    }

    @Override // defpackage.ci3
    public final int minIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        int iC0 = la3Var.c0(i);
        int iMo10roundToPx0680j_4 = !Float.isNaN(this.m) ? ma3Var.mo10roundToPx0680j_4(this.m) : 0;
        return iC0 < iMo10roundToPx0680j_4 ? iMo10roundToPx0680j_4 : iC0;
    }

    @Override // defpackage.ci3
    public final int minIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        int iP = la3Var.p(i);
        int iMo10roundToPx0680j_4 = !Float.isNaN(this.i) ? ma3Var.mo10roundToPx0680j_4(this.i) : 0;
        return iP < iMo10roundToPx0680j_4 ? iMo10roundToPx0680j_4 : iP;
    }
}
