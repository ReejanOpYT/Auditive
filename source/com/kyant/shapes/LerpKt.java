package com.kyant.shapes;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class LerpKt {
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    public static final RoundedRectangularShape lerp(RoundedRectangularShape roundedRectangularShape, RoundedRectangularShape roundedRectangularShape2, float f) {
        roundedRectangularShape.getClass();
        roundedRectangularShape2.getClass();
        if (f == 0.0f) {
            return roundedRectangularShape;
        }
        if (f == 1.0f) {
            return roundedRectangularShape2;
        }
        RoundedCornerStyle style = roundedRectangularShape.getStyle();
        RoundedCornerStyle style2 = roundedRectangularShape2.getStyle();
        if (style == null || style2 == null) {
            if (style == null) {
                if (style2 == null) {
                    style = null;
                } else {
                    style = style2;
                }
            }
        } else if (f >= 0.5f) {
            style = style2;
        }
        return new LerpRoundedRectangle(roundedRectangularShape, roundedRectangularShape2, f, style);
    }

    public static final RoundedRectangularShape lerp(RoundedRectangularShape roundedRectangularShape, RoundedRectangularShape roundedRectangularShape2, float f, RoundedCornerStyle roundedCornerStyle) {
        roundedRectangularShape.getClass();
        roundedRectangularShape2.getClass();
        roundedCornerStyle.getClass();
        if (f == 0.0f) {
            return roundedRectangularShape;
        }
        return f == 1.0f ? roundedRectangularShape2 : new LerpRoundedRectangle(roundedRectangularShape, roundedRectangularShape2, f, roundedCornerStyle);
    }
}
