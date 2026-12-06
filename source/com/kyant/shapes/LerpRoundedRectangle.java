package com.kyant.shapes;

import defpackage.a05;
import defpackage.be1;
import defpackage.en6;
import defpackage.g21;
import defpackage.jc1;
import defpackage.th3;
import defpackage.tr5;
import defpackage.ua3;
import defpackage.yz4;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class LerpRoundedRectangle implements RoundedRectangularShape {
    private final float fraction;
    private final RoundedRectangularShape start;
    private final RoundedRectangularShape stop;
    private final RoundedCornerStyle style;

    public LerpRoundedRectangle(RoundedRectangularShape roundedRectangularShape, RoundedRectangularShape roundedRectangularShape2, float f, RoundedCornerStyle roundedCornerStyle) {
        roundedRectangularShape.getClass();
        roundedRectangularShape2.getClass();
        this.start = roundedRectangularShape;
        this.stop = roundedRectangularShape2;
        this.fraction = f;
        this.style = roundedCornerStyle;
    }

    public static /* synthetic */ LerpRoundedRectangle copy$default(LerpRoundedRectangle lerpRoundedRectangle, RoundedRectangularShape roundedRectangularShape, RoundedRectangularShape roundedRectangularShape2, float f, RoundedCornerStyle roundedCornerStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            roundedRectangularShape = lerpRoundedRectangle.start;
        }
        if ((i & 2) != 0) {
            roundedRectangularShape2 = lerpRoundedRectangle.stop;
        }
        if ((i & 4) != 0) {
            f = lerpRoundedRectangle.fraction;
        }
        if ((i & 8) != 0) {
            roundedCornerStyle = lerpRoundedRectangle.style;
        }
        return lerpRoundedRectangle.copy(roundedRectangularShape, roundedRectangularShape2, f, roundedCornerStyle);
    }

    public final RoundedRectangularShape component1() {
        return this.start;
    }

    public final RoundedRectangularShape component2() {
        return this.stop;
    }

    public final float component3() {
        return this.fraction;
    }

    public final RoundedCornerStyle component4() {
        return this.style;
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public LerpRoundedRectangle copy(RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        return new LerpRoundedRectangle(this.start, this.stop, this.fraction, roundedCornerStyle);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    /* JADX INFO: renamed from: corners-Pq9zytI */
    public RoundedRectangularShape.Corners mo109cornersPq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        RoundedRectangularShape.Corners cornersMo109cornersPq9zytI = this.start.mo109cornersPq9zytI(j, th3Var, jc1Var);
        RoundedRectangularShape.Corners cornersMo109cornersPq9zytI2 = this.stop.mo109cornersPq9zytI(j, th3Var, jc1Var);
        if (ua3.m(cornersMo109cornersPq9zytI, cornersMo109cornersPq9zytI2)) {
            return cornersMo109cornersPq9zytI;
        }
        float fC = en6.c(j) * 0.5f;
        float fI0 = be1.i0(cornersMo109cornersPq9zytI.getTopLeft(), cornersMo109cornersPq9zytI2.getTopLeft(), this.fraction);
        if (fI0 < 0.0f) {
            fI0 = 0.0f;
        }
        if (fI0 > fC) {
            fI0 = fC;
        }
        float fI1 = be1.i0(cornersMo109cornersPq9zytI.getTopRight(), cornersMo109cornersPq9zytI2.getTopRight(), this.fraction);
        if (fI1 < 0.0f) {
            fI1 = 0.0f;
        }
        if (fI1 > fC) {
            fI1 = fC;
        }
        float fI2 = be1.i0(cornersMo109cornersPq9zytI.getBottomRight(), cornersMo109cornersPq9zytI2.getBottomRight(), this.fraction);
        if (fI2 < 0.0f) {
            fI2 = 0.0f;
        }
        if (fI2 > fC) {
            fI2 = fC;
        }
        float fI3 = be1.i0(cornersMo109cornersPq9zytI.getBottomLeft(), cornersMo109cornersPq9zytI2.getBottomLeft(), this.fraction);
        float f = fI3 >= 0.0f ? fI3 : 0.0f;
        if (f <= fC) {
            fC = f;
        }
        return new RoundedRectangularShape.Corners(fI0, fI1, fI2, fC);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape, defpackage.ij6
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public a05 mo88createOutlinePq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        RoundedRectangularShape.Corners cornersMo109cornersPq9zytI = mo109cornersPq9zytI(j, th3Var, jc1Var);
        if (getStyle() == null) {
            return new yz4(new tr5(0.0f, 0.0f, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return (cornersMo109cornersPq9zytI.getTopLeft() == cornersMo109cornersPq9zytI.getTopRight() && cornersMo109cornersPq9zytI.getTopRight() == cornersMo109cornersPq9zytI.getBottomRight() && cornersMo109cornersPq9zytI.getBottomRight() == cornersMo109cornersPq9zytI.getBottomLeft()) ? RoundedRectangleOutlineKt.m142roundedRectangleOutlinePq9zytI(j, cornersMo109cornersPq9zytI.getTopLeft(), getStyle()) : RoundedRectangleOutlineKt.m141roundedRectangleOutlineLjSzlW0(j, cornersMo109cornersPq9zytI.getTopLeft(), cornersMo109cornersPq9zytI.getTopRight(), cornersMo109cornersPq9zytI.getBottomRight(), cornersMo109cornersPq9zytI.getBottomLeft(), getStyle());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LerpRoundedRectangle)) {
            return false;
        }
        LerpRoundedRectangle lerpRoundedRectangle = (LerpRoundedRectangle) obj;
        return ua3.m(this.start, lerpRoundedRectangle.start) && ua3.m(this.stop, lerpRoundedRectangle.stop) && Float.compare(this.fraction, lerpRoundedRectangle.fraction) == 0 && this.style == lerpRoundedRectangle.style;
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final RoundedRectangularShape getStart() {
        return this.start;
    }

    public final RoundedRectangularShape getStop() {
        return this.stop;
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public RoundedCornerStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        int iB = g21.b(this.fraction, (this.stop.hashCode() + (this.start.hashCode() * 31)) * 31, 31);
        RoundedCornerStyle roundedCornerStyle = this.style;
        return iB + (roundedCornerStyle == null ? 0 : roundedCornerStyle.hashCode());
    }

    public String toString() {
        return "LerpRoundedRectangle(start=" + this.start + ", stop=" + this.stop + ", fraction=" + this.fraction + ", style=" + this.style + ")";
    }

    public final LerpRoundedRectangle copy(RoundedRectangularShape roundedRectangularShape, RoundedRectangularShape roundedRectangularShape2, float f, RoundedCornerStyle roundedCornerStyle) {
        roundedRectangularShape.getClass();
        roundedRectangularShape2.getClass();
        return new LerpRoundedRectangle(roundedRectangularShape, roundedRectangularShape2, f, roundedCornerStyle);
    }
}
