package com.kyant.shapes;

import defpackage.a05;
import defpackage.ed0;
import defpackage.en6;
import defpackage.jc1;
import defpackage.th3;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UnevenRoundedRectangle implements RoundedRectangularShape {
    public static final int $stable = 0;
    private final RectangleCornerRadii cornerRadii;
    private final RoundedCornerStyle style;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[th3.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UnevenRoundedRectangle(float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? RoundedCornerStyle.Continuous : roundedCornerStyle, null);
    }

    public static /* synthetic */ UnevenRoundedRectangle copy$default(UnevenRoundedRectangle unevenRoundedRectangle, RectangleCornerRadii rectangleCornerRadii, RoundedCornerStyle roundedCornerStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            rectangleCornerRadii = unevenRoundedRectangle.cornerRadii;
        }
        if ((i & 2) != 0) {
            roundedCornerStyle = unevenRoundedRectangle.getStyle();
        }
        return unevenRoundedRectangle.copy(rectangleCornerRadii, roundedCornerStyle);
    }

    /* JADX INFO: renamed from: copy-lDy3nrA$default, reason: not valid java name */
    public static /* synthetic */ UnevenRoundedRectangle m143copylDy3nrA$default(UnevenRoundedRectangle unevenRoundedRectangle, float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            f = unevenRoundedRectangle.cornerRadii.m133getTopStartD9Ej5fM();
        }
        if ((i & 2) != 0) {
            f2 = unevenRoundedRectangle.cornerRadii.m132getTopEndD9Ej5fM();
        }
        if ((i & 4) != 0) {
            f3 = unevenRoundedRectangle.cornerRadii.m130getBottomEndD9Ej5fM();
        }
        if ((i & 8) != 0) {
            f4 = unevenRoundedRectangle.cornerRadii.m131getBottomStartD9Ej5fM();
        }
        if ((i & 16) != 0) {
            roundedCornerStyle = unevenRoundedRectangle.getStyle();
        }
        RoundedCornerStyle roundedCornerStyle2 = roundedCornerStyle;
        float f5 = f3;
        return unevenRoundedRectangle.m144copylDy3nrA(f, f2, f5, f4, roundedCornerStyle2);
    }

    public final UnevenRoundedRectangle copy(RectangleCornerRadii rectangleCornerRadii, RoundedCornerStyle roundedCornerStyle) {
        rectangleCornerRadii.getClass();
        roundedCornerStyle.getClass();
        return new UnevenRoundedRectangle(rectangleCornerRadii, roundedCornerStyle);
    }

    /* JADX INFO: renamed from: copy-lDy3nrA, reason: not valid java name */
    public final UnevenRoundedRectangle m144copylDy3nrA(float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        return new UnevenRoundedRectangle(f, f2, f3, f4, roundedCornerStyle, null);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    /* JADX INFO: renamed from: corners-Pq9zytI */
    public RoundedRectangularShape.Corners mo109cornersPq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        float fC = en6.c(j) * 0.5f;
        float fMo16toPx0680j_4 = jc1Var.mo16toPx0680j_4(this.cornerRadii.m133getTopStartD9Ej5fM());
        if (fMo16toPx0680j_4 < 0.0f) {
            fMo16toPx0680j_4 = 0.0f;
        }
        if (fMo16toPx0680j_4 > fC) {
            fMo16toPx0680j_4 = fC;
        }
        float fMo16toPx0680j_5 = jc1Var.mo16toPx0680j_4(this.cornerRadii.m132getTopEndD9Ej5fM());
        if (fMo16toPx0680j_5 < 0.0f) {
            fMo16toPx0680j_5 = 0.0f;
        }
        if (fMo16toPx0680j_5 > fC) {
            fMo16toPx0680j_5 = fC;
        }
        float fMo16toPx0680j_6 = jc1Var.mo16toPx0680j_4(this.cornerRadii.m130getBottomEndD9Ej5fM());
        if (fMo16toPx0680j_6 < 0.0f) {
            fMo16toPx0680j_6 = 0.0f;
        }
        if (fMo16toPx0680j_6 > fC) {
            fMo16toPx0680j_6 = fC;
        }
        float fMo16toPx0680j_7 = jc1Var.mo16toPx0680j_4(this.cornerRadii.m131getBottomStartD9Ej5fM());
        float f = fMo16toPx0680j_7 >= 0.0f ? fMo16toPx0680j_7 : 0.0f;
        if (f <= fC) {
            fC = f;
        }
        int iOrdinal = th3Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                ed0.b();
                return null;
            }
            float f2 = fMo16toPx0680j_6;
            fMo16toPx0680j_6 = fC;
            fC = f2;
            float f3 = fMo16toPx0680j_5;
            fMo16toPx0680j_5 = fMo16toPx0680j_4;
            fMo16toPx0680j_4 = f3;
        }
        return new RoundedRectangularShape.Corners(fMo16toPx0680j_4, fMo16toPx0680j_5, fMo16toPx0680j_6, fC);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape, defpackage.ij6
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public a05 mo88createOutlinePq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        RoundedRectangularShape.Corners cornersMo109cornersPq9zytI = mo109cornersPq9zytI(j, th3Var, jc1Var);
        return RoundedRectangleOutlineKt.m141roundedRectangleOutlineLjSzlW0(j, cornersMo109cornersPq9zytI.getTopLeft(), cornersMo109cornersPq9zytI.getTopRight(), cornersMo109cornersPq9zytI.getBottomRight(), cornersMo109cornersPq9zytI.getBottomLeft(), getStyle());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnevenRoundedRectangle)) {
            return false;
        }
        UnevenRoundedRectangle unevenRoundedRectangle = (UnevenRoundedRectangle) obj;
        return ua3.m(this.cornerRadii, unevenRoundedRectangle.cornerRadii) && getStyle() == unevenRoundedRectangle.getStyle();
    }

    public final RectangleCornerRadii getCornerRadii() {
        return this.cornerRadii;
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public RoundedCornerStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        return getStyle().hashCode() + (this.cornerRadii.hashCode() * 31);
    }

    public String toString() {
        return "RoundedRectangle(cornerRadii=" + this.cornerRadii + ", style=" + getStyle() + ")";
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public UnevenRoundedRectangle copy(RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        return new UnevenRoundedRectangle(this.cornerRadii, roundedCornerStyle);
    }

    public UnevenRoundedRectangle(RectangleCornerRadii rectangleCornerRadii, RoundedCornerStyle roundedCornerStyle) {
        rectangleCornerRadii.getClass();
        roundedCornerStyle.getClass();
        this.cornerRadii = rectangleCornerRadii;
        this.style = roundedCornerStyle;
    }

    public /* synthetic */ UnevenRoundedRectangle(RectangleCornerRadii rectangleCornerRadii, RoundedCornerStyle roundedCornerStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(rectangleCornerRadii, (i & 2) != 0 ? RoundedCornerStyle.Continuous : roundedCornerStyle);
    }

    public /* synthetic */ UnevenRoundedRectangle(float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, roundedCornerStyle);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private UnevenRoundedRectangle(float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle) {
        this(new RectangleCornerRadii(f, f2, f3, f4, null), roundedCornerStyle);
        roundedCornerStyle.getClass();
    }
}
