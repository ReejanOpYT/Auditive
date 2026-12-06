package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zn3 implements LineHeightSpan {
    public final float i;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final float p;
    public final int q;
    public int r = Integer.MIN_VALUE;
    public int s = Integer.MIN_VALUE;
    public int t = Integer.MIN_VALUE;
    public int u = Integer.MIN_VALUE;
    public int v;
    public int w;

    public zn3(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.i = f;
        this.m = i;
        this.n = z;
        this.o = z2;
        this.p = f2;
        this.q = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            d43.b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        double dCeil;
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean z = i == 0;
        boolean z2 = i2 == this.m;
        int i7 = this.q;
        boolean z3 = this.o;
        boolean z4 = this.n;
        if (z && z2 && z4 && z3 && i7 != 2) {
            return;
        }
        if (this.r == Integer.MIN_VALUE) {
            int i8 = i5 - i6;
            int iCeil = (int) Math.ceil(this.i);
            int i9 = iCeil - i8;
            if (i7 != 1 || i9 > 0) {
                float fAbs = this.p;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                if (i9 <= 0) {
                    dCeil = Math.ceil(i9 * fAbs);
                } else {
                    dCeil = Math.ceil((1.0f - fAbs) * i9);
                }
                int i10 = (int) dCeil;
                int i11 = fontMetricsInt.descent;
                int i12 = i10 + i11;
                this.t = i12;
                int i13 = i12 - iCeil;
                this.s = i13;
                if (i7 == 0 || i9 >= 0) {
                    if (z4) {
                        i13 = fontMetricsInt.ascent;
                    }
                    this.r = i13;
                    if (z3) {
                        i12 = i11;
                    }
                    this.u = i12;
                    this.v = fontMetricsInt.ascent - i13;
                    this.w = i12 - i11;
                } else if (i7 == 2) {
                    int i14 = fontMetricsInt.ascent;
                    this.r = z4 ? Math.max(i14, i13) : Math.min(i14, i13);
                    int i15 = fontMetricsInt.descent;
                    int i16 = this.t;
                    this.u = z3 ? Math.min(i15, i16) : Math.max(i15, i16);
                    this.v = 0;
                    this.w = 0;
                }
            } else {
                int i17 = fontMetricsInt.ascent;
                this.s = i17;
                int i18 = fontMetricsInt.descent;
                this.t = i18;
                this.r = i17;
                this.u = i18;
                this.v = 0;
                this.w = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.r : this.s;
        fontMetricsInt.descent = z2 ? this.u : this.t;
    }
}
