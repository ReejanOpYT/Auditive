package com.kyant.shapes;

import defpackage.a05;
import defpackage.ed0;
import defpackage.en6;
import defpackage.g21;
import defpackage.hm1;
import defpackage.jc1;
import defpackage.th3;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class CopyRoundedRectangle implements RoundedRectangularShape {
    private final float bottomEnd;
    private final float bottomStart;
    private final RoundedRectangularShape shape;
    private final RoundedCornerStyle style;
    private final float topEnd;
    private final float topStart;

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

    private CopyRoundedRectangle(RoundedRectangularShape roundedRectangularShape, float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle) {
        roundedRectangularShape.getClass();
        roundedCornerStyle.getClass();
        this.shape = roundedRectangularShape;
        this.topStart = f;
        this.topEnd = f2;
        this.bottomEnd = f3;
        this.bottomStart = f4;
        this.style = roundedCornerStyle;
    }

    /* JADX INFO: renamed from: copy-YLPp7PM$default, reason: not valid java name */
    public static /* synthetic */ CopyRoundedRectangle m114copyYLPp7PM$default(CopyRoundedRectangle copyRoundedRectangle, RoundedRectangularShape roundedRectangularShape, float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            roundedRectangularShape = copyRoundedRectangle.shape;
        }
        if ((i & 2) != 0) {
            f = copyRoundedRectangle.topStart;
        }
        if ((i & 4) != 0) {
            f2 = copyRoundedRectangle.topEnd;
        }
        if ((i & 8) != 0) {
            f3 = copyRoundedRectangle.bottomEnd;
        }
        if ((i & 16) != 0) {
            f4 = copyRoundedRectangle.bottomStart;
        }
        if ((i & 32) != 0) {
            roundedCornerStyle = copyRoundedRectangle.style;
        }
        float f5 = f4;
        RoundedCornerStyle roundedCornerStyle2 = roundedCornerStyle;
        return copyRoundedRectangle.m119copyYLPp7PM(roundedRectangularShape, f, f2, f3, f5, roundedCornerStyle2);
    }

    public final RoundedRectangularShape component1() {
        return this.shape;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public final float m115component2D9Ej5fM() {
        return this.topStart;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name */
    public final float m116component3D9Ej5fM() {
        return this.topEnd;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    public final float m117component4D9Ej5fM() {
        return this.bottomEnd;
    }

    /* JADX INFO: renamed from: component5-D9Ej5fM, reason: not valid java name */
    public final float m118component5D9Ej5fM() {
        return this.bottomStart;
    }

    public final RoundedCornerStyle component6() {
        return this.style;
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public CopyRoundedRectangle copy(RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        return new CopyRoundedRectangle(this.shape, this.topStart, this.topEnd, this.bottomEnd, this.bottomStart, roundedCornerStyle, null);
    }

    /* JADX INFO: renamed from: copy-YLPp7PM, reason: not valid java name */
    public final CopyRoundedRectangle m119copyYLPp7PM(RoundedRectangularShape roundedRectangularShape, float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle) {
        roundedRectangularShape.getClass();
        roundedCornerStyle.getClass();
        return new CopyRoundedRectangle(roundedRectangularShape, f, f2, f3, f4, roundedCornerStyle, null);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    /* JADX INFO: renamed from: corners-Pq9zytI */
    public RoundedRectangularShape.Corners mo109cornersPq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        float f;
        th3Var.getClass();
        jc1Var.getClass();
        RoundedRectangularShape.Corners cornersMo109cornersPq9zytI = this.shape.mo109cornersPq9zytI(j, th3Var, jc1Var);
        float fC = en6.c(j) * 0.5f;
        float topLeft = cornersMo109cornersPq9zytI.getTopLeft();
        float topRight = cornersMo109cornersPq9zytI.getTopRight();
        float bottomRight = cornersMo109cornersPq9zytI.getBottomRight();
        float bottomLeft = cornersMo109cornersPq9zytI.getBottomLeft();
        int iOrdinal = th3Var.ordinal();
        if (iOrdinal == 0) {
            if (!Float.isNaN(this.topStart)) {
                topLeft = jc1Var.mo16toPx0680j_4(this.topStart);
                if (topLeft < 0.0f) {
                    topLeft = 0.0f;
                }
                if (topLeft > fC) {
                    topLeft = fC;
                }
            }
            if (!Float.isNaN(this.topEnd)) {
                float fMo16toPx0680j_4 = jc1Var.mo16toPx0680j_4(this.topEnd);
                if (fMo16toPx0680j_4 < 0.0f) {
                    fMo16toPx0680j_4 = 0.0f;
                }
                topRight = fMo16toPx0680j_4 > fC ? fC : fMo16toPx0680j_4;
            }
            if (!Float.isNaN(this.bottomEnd)) {
                float fMo16toPx0680j_5 = jc1Var.mo16toPx0680j_4(this.bottomEnd);
                if (fMo16toPx0680j_5 < 0.0f) {
                    fMo16toPx0680j_5 = 0.0f;
                }
                bottomRight = fMo16toPx0680j_5 > fC ? fC : fMo16toPx0680j_5;
            }
            if (!Float.isNaN(this.bottomStart)) {
                float fMo16toPx0680j_6 = jc1Var.mo16toPx0680j_4(this.bottomStart);
                f = fMo16toPx0680j_6 >= 0.0f ? fMo16toPx0680j_6 : 0.0f;
                if (f <= fC) {
                    fC = f;
                }
                bottomLeft = fC;
            }
        } else {
            if (iOrdinal != 1) {
                ed0.b();
                return null;
            }
            if (!Float.isNaN(this.topStart)) {
                float fMo16toPx0680j_7 = jc1Var.mo16toPx0680j_4(this.topStart);
                if (fMo16toPx0680j_7 < 0.0f) {
                    fMo16toPx0680j_7 = 0.0f;
                }
                topRight = fMo16toPx0680j_7 > fC ? fC : fMo16toPx0680j_7;
            }
            if (!Float.isNaN(this.topEnd)) {
                topLeft = jc1Var.mo16toPx0680j_4(this.topEnd);
                if (topLeft < 0.0f) {
                    topLeft = 0.0f;
                }
                if (topLeft > fC) {
                    topLeft = fC;
                }
            }
            if (!Float.isNaN(this.bottomEnd)) {
                float fMo16toPx0680j_8 = jc1Var.mo16toPx0680j_4(this.bottomEnd);
                if (fMo16toPx0680j_8 < 0.0f) {
                    fMo16toPx0680j_8 = 0.0f;
                }
                bottomLeft = fMo16toPx0680j_8 > fC ? fC : fMo16toPx0680j_8;
            }
            if (!Float.isNaN(this.bottomStart)) {
                float fMo16toPx0680j_9 = jc1Var.mo16toPx0680j_4(this.bottomStart);
                f = fMo16toPx0680j_9 >= 0.0f ? fMo16toPx0680j_9 : 0.0f;
                if (f <= fC) {
                    fC = f;
                }
                bottomRight = fC;
            }
        }
        return new RoundedRectangularShape.Corners(topLeft, topRight, bottomRight, bottomLeft);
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
        if (!(obj instanceof CopyRoundedRectangle)) {
            return false;
        }
        CopyRoundedRectangle copyRoundedRectangle = (CopyRoundedRectangle) obj;
        return ua3.m(this.shape, copyRoundedRectangle.shape) && hm1.b(this.topStart, copyRoundedRectangle.topStart) && hm1.b(this.topEnd, copyRoundedRectangle.topEnd) && hm1.b(this.bottomEnd, copyRoundedRectangle.bottomEnd) && hm1.b(this.bottomStart, copyRoundedRectangle.bottomStart) && this.style == copyRoundedRectangle.style;
    }

    /* JADX INFO: renamed from: getBottomEnd-D9Ej5fM, reason: not valid java name */
    public final float m120getBottomEndD9Ej5fM() {
        return this.bottomEnd;
    }

    /* JADX INFO: renamed from: getBottomStart-D9Ej5fM, reason: not valid java name */
    public final float m121getBottomStartD9Ej5fM() {
        return this.bottomStart;
    }

    public final RoundedRectangularShape getShape() {
        return this.shape;
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public RoundedCornerStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: getTopEnd-D9Ej5fM, reason: not valid java name */
    public final float m122getTopEndD9Ej5fM() {
        return this.topEnd;
    }

    /* JADX INFO: renamed from: getTopStart-D9Ej5fM, reason: not valid java name */
    public final float m123getTopStartD9Ej5fM() {
        return this.topStart;
    }

    public int hashCode() {
        return this.style.hashCode() + g21.b(this.bottomStart, g21.b(this.bottomEnd, g21.b(this.topEnd, g21.b(this.topStart, this.shape.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        RoundedRectangularShape roundedRectangularShape = this.shape;
        String strC = hm1.c(this.topStart);
        String strC2 = hm1.c(this.topEnd);
        String strC3 = hm1.c(this.bottomEnd);
        String strC4 = hm1.c(this.bottomStart);
        RoundedCornerStyle roundedCornerStyle = this.style;
        StringBuilder sb = new StringBuilder("CopyRoundedRectangle(shape=");
        sb.append(roundedRectangularShape);
        sb.append(", topStart=");
        sb.append(strC);
        sb.append(", topEnd=");
        g21.x(sb, strC2, ", bottomEnd=", strC3, ", bottomStart=");
        sb.append(strC4);
        sb.append(", style=");
        sb.append(roundedCornerStyle);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ CopyRoundedRectangle(RoundedRectangularShape roundedRectangularShape, float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle, DefaultConstructorMarker defaultConstructorMarker) {
        this(roundedRectangularShape, f, f2, f3, f4, roundedCornerStyle);
    }
}
