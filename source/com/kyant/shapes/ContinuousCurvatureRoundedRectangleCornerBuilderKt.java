package com.kyant.shapes;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ContinuousCurvatureRoundedRectangleCornerBuilderKt {
    private static final double FRAC_1_SQRT_2 = 0.7071067811865476d;
    private static final double FRAC_PI_4 = 0.7853981633974483d;
    private static final double SQRT_2 = 1.4142135623730951d;

    /* JADX INFO: Access modifiers changed from: private */
    public static final double solveCubicSingle(double d, double d2, double d3, double d4) {
        double d5 = d * d;
        double d6 = (((d3 * 3.0d) / d) - ((d2 * d2) / d5)) / 3.0d;
        double d7 = (((d4 * 27.0d) / d) + (((((d2 * 2.0d) * d2) * d2) / (d5 * d)) - (((9.0d * d2) * d3) / d5))) / 27.0d;
        double dSqrt = Math.sqrt((((d6 * d6) * d6) / 27.0d) + ((d7 * d7) / 4.0d));
        double d8 = (-d7) / 2.0d;
        return (Math.cbrt(d8 - dSqrt) + Math.cbrt(d8 + dSqrt)) - (d2 / (d * 3.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double solveDepressedQuarticSingle(double d, double d2, double d3) {
        double d4 = (-d) / 2.0d;
        double d5 = -d3;
        double d6 = ((d5 * 3.0d) - (d4 * d4)) / 3.0d;
        double d7 = -d6;
        double dAcos = Math.acos((-((((((d3 * d) / 2.0d) - ((d2 * d2) / 8.0d)) * 27.0d) + ((((d4 * 2.0d) * d4) * d4) - ((9.0d * d4) * d5))) / 27.0d)) / (Math.sqrt(((d7 * d6) * d6) / 27.0d) * 2.0d));
        double dCos = (Math.cos(dAcos / 3.0d) * (Math.sqrt(d7 / 3.0d) * 2.0d)) - (d4 / 3.0d);
        double dSqrt = Math.sqrt((dCos * 2.0d) - d);
        return (dSqrt - Math.sqrt((dSqrt * dSqrt) - (((d2 / (dSqrt * 2.0d)) + dCos) * 4.0d))) / 2.0d;
    }
}
