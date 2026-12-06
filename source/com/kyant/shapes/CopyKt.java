package com.kyant.shapes;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class CopyKt {
    public static final UnevenRoundedRectangle copy(RoundedRectangularShape roundedRectangularShape, RectangleCornerRadii rectangleCornerRadii, RoundedCornerStyle roundedCornerStyle) {
        roundedRectangularShape.getClass();
        rectangleCornerRadii.getClass();
        roundedCornerStyle.getClass();
        return new UnevenRoundedRectangle(rectangleCornerRadii, roundedCornerStyle);
    }

    public static /* synthetic */ UnevenRoundedRectangle copy$default(RoundedRectangularShape roundedRectangularShape, RectangleCornerRadii rectangleCornerRadii, RoundedCornerStyle roundedCornerStyle, int i, Object obj) {
        if ((i & 2) != 0 && (roundedCornerStyle = roundedRectangularShape.getStyle()) == null) {
            roundedCornerStyle = RoundedCornerStyle.Continuous;
        }
        return copy(roundedRectangularShape, rectangleCornerRadii, roundedCornerStyle);
    }

    /* JADX INFO: renamed from: copy-YLPp7PM, reason: not valid java name */
    public static final RoundedRectangularShape m110copyYLPp7PM(RoundedRectangularShape roundedRectangularShape, float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle) {
        roundedRectangularShape.getClass();
        roundedCornerStyle.getClass();
        return new CopyRoundedRectangle(roundedRectangularShape, f, f2, f3, f4, roundedCornerStyle, null);
    }

    /* JADX INFO: renamed from: copy-YLPp7PM$default, reason: not valid java name */
    public static RoundedRectangularShape m111copyYLPp7PM$default(RoundedRectangularShape roundedRectangularShape, float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        if ((i & 4) != 0) {
            f3 = Float.NaN;
        }
        if ((i & 8) != 0) {
            f4 = Float.NaN;
        }
        if ((i & 16) != 0 && (roundedCornerStyle = roundedRectangularShape.getStyle()) == null) {
            roundedCornerStyle = RoundedCornerStyle.Continuous;
        }
        return m110copyYLPp7PM(roundedRectangularShape, f, f2, f3, f4, roundedCornerStyle);
    }

    /* JADX INFO: renamed from: copy-lG28NQ4, reason: not valid java name */
    public static final RoundedRectangle m112copylG28NQ4(RoundedRectangularShape roundedRectangularShape, float f, RoundedCornerStyle roundedCornerStyle) {
        roundedRectangularShape.getClass();
        roundedCornerStyle.getClass();
        return new RoundedRectangle(f, roundedCornerStyle, null);
    }

    /* JADX INFO: renamed from: copy-lG28NQ4$default, reason: not valid java name */
    public static /* synthetic */ RoundedRectangle m113copylG28NQ4$default(RoundedRectangularShape roundedRectangularShape, float f, RoundedCornerStyle roundedCornerStyle, int i, Object obj) {
        if ((i & 2) != 0 && (roundedCornerStyle = roundedRectangularShape.getStyle()) == null) {
            roundedCornerStyle = RoundedCornerStyle.Continuous;
        }
        return m112copylG28NQ4(roundedRectangularShape, f, roundedCornerStyle);
    }
}
