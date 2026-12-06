package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q67 {
    public final p67 a;
    public final vg4 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public q67(p67 p67Var, vg4 vg4Var, long j) {
        float lineBaseline;
        this.a = p67Var;
        this.b = vg4Var;
        this.c = j;
        ArrayList arrayList = vg4Var.h;
        float fH = 0.0f;
        if (arrayList.isEmpty()) {
            lineBaseline = 0.0f;
        } else {
            o67 o67Var = ((s25) arrayList.get(0)).a.d;
            Paint.FontMetricsInt fontMetricsInt = o67Var.l;
            lineBaseline = o67Var.h + ((o67Var.g + (-1) != 0 || fontMetricsInt == null) ? o67Var.f.getLineBaseline(0) : o67Var.h(0) - fontMetricsInt.ascent) + 0.0f;
        }
        this.d = lineBaseline;
        if (!arrayList.isEmpty()) {
            s25 s25Var = (s25) on0.t0(arrayList);
            o67 o67Var2 = s25Var.a.d;
            int i = o67Var2.g - 1;
            Paint.FontMetricsInt fontMetricsInt2 = o67Var2.l;
            fH = o67Var2.h + (fontMetricsInt2 != null ? o67Var2.h(i) - fontMetricsInt2.ascent : o67Var2.f.getLineBaseline(i)) + 0.0f + s25Var.f;
        }
        this.e = fH;
        this.f = vg4Var.g;
    }

    public final cw5 a(int i) {
        vg4 vg4Var = this.b;
        vg4Var.l(i);
        int length = ((ul) vg4Var.a.m).m.length();
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(i == length ? arrayList.size() - 1 : bc1.n(i, arrayList));
        return s25Var.a.d.f.isRtlCharAt(s25Var.d(i)) ? cw5.m : cw5.i;
    }

    public final tr5 b(int i) {
        float fJ;
        float fJ2;
        float fI;
        float fI2;
        vg4 vg4Var = this.b;
        vg4Var.k(i);
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(bc1.n(i, arrayList));
        rg rgVar = s25Var.a;
        int iD = s25Var.d(i);
        CharSequence charSequence = rgVar.e;
        if (iD < 0 || iD >= charSequence.length()) {
            d43.a("offset(" + iD + ") is out of bounds [0," + charSequence.length() + ")");
        }
        o67 o67Var = rgVar.d;
        int iF = o67Var.f(iD);
        float fH = o67Var.h(iF);
        float fD = o67Var.d(iF);
        Layout layout = o67Var.f;
        boolean z = layout.getParagraphDirection(iF) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fI = o67Var.j(iD, false);
                fI2 = o67Var.j(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fI = o67Var.i(iD, false);
                fI2 = o67Var.i(iD + 1, true);
            } else {
                fJ = o67Var.j(iD, false);
                fJ2 = o67Var.j(iD + 1, true);
            }
            float f = fI;
            fJ = fI2;
            fJ2 = f;
        } else {
            fJ = o67Var.i(iD, false);
            fJ2 = o67Var.i(iD + 1, true);
        }
        RectF rectF = new RectF(fJ, fH, fJ2, fD);
        return s25Var.a(new tr5(rectF.left, rectF.top + 0.0f, rectF.right, rectF.bottom + 0.0f));
    }

    public final tr5 c(int i) {
        vg4 vg4Var = this.b;
        vg4Var.l(i);
        int length = ((ul) vg4Var.a.m).m.length();
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(i == length ? arrayList.size() - 1 : bc1.n(i, arrayList));
        rg rgVar = s25Var.a;
        int iD = s25Var.d(i);
        CharSequence charSequence = rgVar.e;
        o67 o67Var = rgVar.d;
        if (iD < 0 || iD > charSequence.length()) {
            d43.a("offset(" + iD + ") is out of bounds [0," + charSequence.length() + "]");
        }
        float fI = o67Var.i(iD, false);
        int iF = o67Var.f(iD);
        return s25Var.a(new tr5(fI, o67Var.h(iF) + 0.0f, fI, o67Var.d(iF) + 0.0f));
    }

    public final float d(int i, boolean z) {
        vg4 vg4Var = this.b;
        vg4Var.l(i);
        int length = ((ul) vg4Var.a.m).m.length();
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(i == length ? arrayList.size() - 1 : bc1.n(i, arrayList));
        rg rgVar = s25Var.a;
        int iD = s25Var.d(i);
        o67 o67Var = rgVar.d;
        return z ? o67Var.i(iD, false) : o67Var.j(iD, false);
    }

    public final float e(int i) {
        vg4 vg4Var = this.b;
        vg4Var.m(i);
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(bc1.o(i, arrayList));
        rg rgVar = s25Var.a;
        int i2 = i - s25Var.d;
        o67 o67Var = rgVar.d;
        return o67Var.f.getLineLeft(i2) + (i2 == o67Var.g + (-1) ? o67Var.j : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q67) {
            q67 q67Var = (q67) obj;
            if (ua3.m(this.a, q67Var.a) && this.b == q67Var.b && j83.a(this.c, q67Var.c) && this.d == q67Var.d && this.e == q67Var.e && this.f.equals(q67Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final float f(int i) {
        vg4 vg4Var = this.b;
        vg4Var.m(i);
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(bc1.o(i, arrayList));
        rg rgVar = s25Var.a;
        int i2 = i - s25Var.d;
        o67 o67Var = rgVar.d;
        return o67Var.f.getLineRight(i2) + (i2 == o67Var.g + (-1) ? o67Var.k : 0.0f);
    }

    public final int g(int i) {
        vg4 vg4Var = this.b;
        vg4Var.m(i);
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(bc1.o(i, arrayList));
        rg rgVar = s25Var.a;
        return rgVar.d.f.getLineStart(i - s25Var.d) + s25Var.b;
    }

    public final cw5 h(int i) {
        vg4 vg4Var = this.b;
        vg4Var.l(i);
        int length = ((ul) vg4Var.a.m).m.length();
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(i == length ? arrayList.size() - 1 : bc1.n(i, arrayList));
        rg rgVar = s25Var.a;
        int iD = s25Var.d(i);
        o67 o67Var = rgVar.d;
        return o67Var.f.getParagraphDirection(o67Var.f(iD)) == 1 ? cw5.i : cw5.m;
    }

    public final int hashCode() {
        return this.f.hashCode() + g21.b(this.e, g21.b(this.d, gn4.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final wg i(int i, int i2) {
        vg4 vg4Var = this.b;
        ul ulVar = (ul) vg4Var.a.m;
        if (i < 0 || i > i2 || i2 > ulVar.m.length()) {
            int length = ulVar.m.length();
            StringBuilder sbR = g21.r(i, i2, "Start(", ") or End(", ") is out of range [0..");
            sbR.append(length);
            sbR.append("), or start > end!");
            d43.a(sbR.toString());
        }
        if (i == i2) {
            return zg.a();
        }
        wg wgVarA = zg.a();
        bc1.q(vg4Var.h, jk6.c(i, i2), new i73(wgVarA, i, i2, (byte) 3));
        return wgVarA;
    }

    public final long j(int i) {
        int iP;
        int iL;
        int iL2;
        vg4 vg4Var = this.b;
        vg4Var.l(i);
        int length = ((ul) vg4Var.a.m).m.length();
        ArrayList arrayList = vg4Var.h;
        s25 s25Var = (s25) arrayList.get(i == length ? arrayList.size() - 1 : bc1.n(i, arrayList));
        rg rgVar = s25Var.a;
        int iD = s25Var.d(i);
        xo xoVarK = rgVar.d.k();
        if (xoVarK.k(xoVarK.p(iD))) {
            xoVarK.c(iD);
            iP = iD;
            while (iP != -1 && (!xoVarK.k(iP) || xoVarK.g(iP))) {
                iP = xoVarK.p(iP);
            }
        } else {
            xoVarK.c(iD);
            if (xoVarK.j(iD)) {
                iP = (!xoVarK.h(iD) || xoVarK.f(iD)) ? xoVarK.p(iD) : iD;
            } else {
                iP = xoVarK.f(iD) ? xoVarK.p(iD) : -1;
            }
        }
        if (iP == -1) {
            iP = iD;
        }
        if (xoVarK.g(xoVarK.l(iD))) {
            xoVarK.c(iD);
            iL = iD;
            while (iL != -1 && (xoVarK.k(iL) || !xoVarK.g(iL))) {
                iL = xoVarK.l(iL);
            }
        } else {
            xoVarK.c(iD);
            if (xoVarK.f(iD)) {
                if (!xoVarK.h(iD) || xoVarK.j(iD)) {
                    iL2 = xoVarK.l(iD);
                    iL = iL2;
                } else {
                    iL = iD;
                }
            } else if (xoVarK.j(iD)) {
                iL2 = xoVarK.l(iD);
                iL = iL2;
            } else {
                iL = -1;
            }
        }
        if (iL != -1) {
            iD = iL;
        }
        return s25Var.b(jk6.c(iP, iD), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + j83.b(this.c) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ")";
    }
}
