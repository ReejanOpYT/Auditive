package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vg4 {
    public final xn0 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public vg4(xn0 xn0Var, long j, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int iG;
        int i5;
        this.a = xn0Var;
        this.b = i;
        if (dw0.j(j) != 0 || dw0.i(j) != 0) {
            d43.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) xn0Var.i;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= size) {
                i3 = 0;
                z = false;
                break;
            }
            t25 t25Var = (t25) arrayList2.get(i6);
            vg vgVar = t25Var.a;
            int iH = dw0.h(j);
            if (dw0.c(j)) {
                i4 = i6;
                iG = dw0.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                i4 = i6;
                iG = dw0.g(j);
            }
            i3 = 0;
            rg rgVar = new rg(vgVar, this.b - i7, i2, fw0.b(0, iH, 0, iG, 5));
            float f2 = rgVar.f + f;
            o67 o67Var = rgVar.d;
            int i8 = i7 + o67Var.g;
            arrayList.add(new s25(rgVar, t25Var.b, t25Var.c, i7, i8, f, f2));
            if (!o67Var.d) {
                if (i8 == this.b) {
                    i5 = i4;
                    if (i5 != o90.B((ArrayList) this.a.i)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = i8;
                f = f2;
            }
            z = true;
            i7 = i8;
            f = f2;
            break;
        }
        this.e = f;
        this.f = i7;
        this.c = z;
        this.h = arrayList;
        this.d = dw0.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = i3; i9 < size2; i9++) {
            s25 s25Var = (s25) arrayList.get(i9);
            List list = s25Var.a.g;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                tr5 tr5Var = (tr5) list.get(i10);
                arrayList4.add(tr5Var != null ? s25Var.a(tr5Var) : null);
            }
            tn0.W(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.a.n).size()) {
            int size4 = ((List) this.a.n).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = on0.B0(arrayList5, arrayList3);
        }
        this.g = arrayList3;
    }

    public static void i(vg4 vg4Var, re0 re0Var, long j, bj6 bj6Var, k47 k47Var, fp1 fp1Var) {
        re0Var.h();
        ArrayList arrayList = vg4Var.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            s25 s25Var = (s25) arrayList.get(i);
            s25Var.a.e(re0Var, j, bj6Var, k47Var, fp1Var);
            re0Var.o(0.0f, s25Var.a.f);
        }
        re0Var.p();
    }

    public static void j(vg4 vg4Var, re0 re0Var, p80 p80Var, float f, bj6 bj6Var, k47 k47Var, fp1 fp1Var) {
        re0Var.h();
        ArrayList arrayList = vg4Var.h;
        if (arrayList.size() <= 1 || (p80Var instanceof br6)) {
            vx4.d0(vg4Var, re0Var, p80Var, f, bj6Var, k47Var, fp1Var);
        } else {
            if (!(p80Var instanceof zi6)) {
                ed0.b();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float f2 = 0.0f;
            for (int i = 0; i < size; i++) {
                rg rgVar = ((s25) arrayList.get(i)).a;
                f2 += rgVar.f;
                fMax = Math.max(fMax, rgVar.c());
            }
            Shader shaderB = ((zi6) p80Var).b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                rg rgVar2 = ((s25) arrayList.get(i2)).a;
                rgVar2.f(re0Var, new q80(shaderB), f, bj6Var, k47Var, fp1Var);
                re0Var.o(0.0f, rgVar2.f);
                matrix.setTranslate(0.0f, -rgVar2.f);
                shaderB.setLocalMatrix(matrix);
            }
        }
        re0Var.p();
    }

    public final void a(long j, float[] fArr) {
        k(b77.f(j));
        l(b77.e(j));
        ys5 ys5Var = new ys5();
        ys5Var.i = 0;
        bc1.q(this.h, j, new h60(j, fArr, ys5Var, new xs5()));
    }

    public final float b(int i) {
        m(i);
        ArrayList arrayList = this.h;
        s25 s25Var = (s25) arrayList.get(bc1.o(i, arrayList));
        rg rgVar = s25Var.a;
        return rgVar.d.d(i - s25Var.d) + s25Var.f;
    }

    public final int c(int i, boolean z) {
        int iE;
        m(i);
        ArrayList arrayList = this.h;
        s25 s25Var = (s25) arrayList.get(bc1.o(i, arrayList));
        rg rgVar = s25Var.a;
        int i2 = i - s25Var.d;
        o67 o67Var = rgVar.d;
        if (z) {
            Layout layout = o67Var.f;
            ThreadLocal threadLocal = s67.a;
            if (layout.getEllipsisCount(i2) <= 0 || o67Var.b != TextUtils.TruncateAt.END) {
                xn0 xn0VarC = o67Var.c();
                Layout layout2 = (Layout) xn0VarC.m;
                iE = xn0VarC.B(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iE = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iE = o67Var.e(i2);
        }
        return iE + s25Var.b;
    }

    public final int d(int i) {
        int iN;
        int length = ((ul) this.a.m).m.length();
        ArrayList arrayList = this.h;
        if (i >= length) {
            iN = arrayList.size() - 1;
        } else {
            iN = i < 0 ? 0 : bc1.n(i, arrayList);
        }
        s25 s25Var = (s25) arrayList.get(iN);
        return s25Var.a.d.f(s25Var.d(i)) + s25Var.d;
    }

    public final int e(float f) {
        int lineForVertical;
        ArrayList arrayList = this.h;
        s25 s25Var = (s25) arrayList.get(bc1.p(arrayList, f));
        int i = s25Var.c - s25Var.b;
        int i2 = s25Var.d;
        if (i == 0) {
            return i2;
        }
        rg rgVar = s25Var.a;
        float f2 = f - s25Var.f;
        o67 o67Var = rgVar.d;
        int i3 = (int) (f2 - 0.0f);
        int i4 = o67Var.g;
        if (i4 <= 0) {
            lineForVertical = 0;
        } else {
            lineForVertical = o67Var.f.getLineForVertical(i3 - o67Var.h);
            int i5 = i4 - 1;
            if (lineForVertical > i5) {
                lineForVertical = i5;
            }
        }
        return lineForVertical + i2;
    }

    public final float f(int i) {
        m(i);
        ArrayList arrayList = this.h;
        s25 s25Var = (s25) arrayList.get(bc1.o(i, arrayList));
        rg rgVar = s25Var.a;
        return rgVar.d.h(i - s25Var.d) + s25Var.f;
    }

    public final int g(long j) {
        int offsetForHorizontal;
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        s25 s25Var = (s25) arrayList.get(bc1.p(arrayList, fIntBitsToFloat));
        int i2 = s25Var.c;
        int i3 = s25Var.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        rg rgVar = s25Var.a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - s25Var.f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        o67 o67Var = rgVar.d;
        int iIntBitsToFloat = (int) (Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) - 0.0f);
        Layout layout = o67Var.f;
        int lineForVertical = layout.getLineForVertical(iIntBitsToFloat - o67Var.h);
        if (lineForVertical >= o67Var.g) {
            offsetForHorizontal = layout.getText().length();
        } else {
            offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (o67Var.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        }
        return offsetForHorizontal + i3;
    }

    public final long h(tr5 tr5Var, int i, hs6 hs6Var) {
        long jB;
        long j;
        float f = tr5Var.b;
        ArrayList arrayList = this.h;
        int iP = bc1.p(arrayList, f);
        float f2 = ((s25) arrayList.get(iP)).g;
        float f3 = tr5Var.d;
        if (f2 >= f3 || iP == arrayList.size() - 1) {
            s25 s25Var = (s25) arrayList.get(iP);
            return s25Var.b(s25Var.a.b(s25Var.c(tr5Var), i, hs6Var), true);
        }
        int iP2 = bc1.p(arrayList, f3);
        long jB2 = b77.b;
        while (true) {
            jB = b77.b;
            if (!b77.b(jB2, jB) || iP > iP2) {
                break;
            }
            s25 s25Var2 = (s25) arrayList.get(iP);
            jB2 = s25Var2.b(s25Var2.a.b(s25Var2.c(tr5Var), i, hs6Var), true);
            iP++;
        }
        if (b77.b(jB2, jB)) {
            return jB;
        }
        while (true) {
            j = b77.b;
            if (!b77.b(jB, j) || iP > iP2) {
                break;
            }
            s25 s25Var3 = (s25) arrayList.get(iP2);
            jB = s25Var3.b(s25Var3.a.b(s25Var3.c(tr5Var), i, hs6Var), true);
            iP2--;
        }
        return b77.b(jB, j) ? jB2 : jk6.c((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void k(int i) {
        ul ulVar = (ul) this.a.m;
        if (i < 0 || i >= ulVar.m.length()) {
            d43.a("offset(" + i + ") is out of bounds [0, " + ulVar.m.length() + ")");
        }
    }

    public final void l(int i) {
        ul ulVar = (ul) this.a.m;
        if (i < 0 || i > ulVar.m.length()) {
            d43.a("offset(" + i + ") is out of bounds [0, " + ulVar.m.length() + "]");
        }
    }

    public final void m(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        d43.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ")");
    }
}
