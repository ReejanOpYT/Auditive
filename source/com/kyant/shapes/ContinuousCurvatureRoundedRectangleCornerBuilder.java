package com.kyant.shapes;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ContinuousCurvatureRoundedRectangleCornerBuilder {
    private final double arcFraction;
    private final double[][][] cache;
    private final double cos;
    private final double cos2;
    private final double cos3;
    private final double cot;
    private final double extendedFraction;
    private final double k0;
    private final double k1;
    private final double k2;
    private final double k3;
    private final double sin;
    private final double sin2;
    private final double sin3;
    private final double theta;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final ContinuousCurvatureRoundedRectangleCornerBuilder Default = new ContinuousCurvatureRoundedRectangleCornerBuilder(0.0d, 0.0d, 3, null);

    public ContinuousCurvatureRoundedRectangleCornerBuilder(double d, double d2) {
        this.extendedFraction = d;
        this.arcFraction = d2;
        double d3 = (1.0d - d2) * 0.7853981633974483d;
        this.theta = d3;
        double dCos = Math.cos(d3);
        this.cos = dCos;
        double dSin = Math.sin(d3);
        this.sin = dSin;
        double dTan = 1.0d / Math.tan(d3);
        this.cot = dTan;
        double d4 = dCos * dCos;
        this.cos2 = d4;
        double d5 = dSin * dSin;
        this.sin2 = d5;
        double d6 = d4 * dCos;
        this.cos3 = d6;
        double d7 = d5 * dSin;
        this.sin3 = d7;
        this.k0 = (((((d5 + 9.0d) * (2.8284271247461903d * dCos)) + ((((1.4142135623730951d - (dSin * 2.0d)) * 2.0d) * d7) - 9.0d)) - (((2.0d * d5) + 9.0d) * (d4 * 2.0d))) * dSin * 2.0d) + ((((8.485281374238571d * d4) + (1.4142135623730951d - (6.0d * dCos))) - (d6 * 4.0d)) * 27.0d * dTan);
        this.k1 = ((((d4 * (-1.1715728752538097d)) + ((1.6568542494923806d * dCos) - 0.5857864376269049d)) * (-81.0d)) * dTan) - ((((d5 + 9.0d) * ((-0.5857864376269049d) * dCos)) + ((d7 * 1.4142135623730951d) + 3.727922061357857d)) * (4.0d * dSin));
        this.k2 = ((dSin * (-0.3431457505076194d)) + (((dCos * (-0.3431457505076194d)) + 0.24264068711928566d) * 9.0d * dTan)) * 9.0d;
        this.k3 = dTan * 2.7136367114850355d;
        this.cache = new double[][][]{new double[][]{buildEvenCornerBezierPoints(0.0d), buildUnevenCornerBezierPoints(0.0d, 1.0d)}, new double[][]{buildUnevenCornerBezierPoints(1.0d, 0.0d), buildEvenCornerBezierPoints(1.0d)}};
    }

    private final double[] buildCornerBezierPoints(double d, double d2) {
        return d == d2 ? buildEvenCornerBezierPoints(d) : buildUnevenCornerBezierPoints(d, d2);
    }

    public static /* synthetic */ double[] buildCornerBezierPoints$default(ContinuousCurvatureRoundedRectangleCornerBuilder continuousCurvatureRoundedRectangleCornerBuilder, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = 1.0d;
        }
        if ((i & 2) != 0) {
            d2 = 1.0d;
        }
        return continuousCurvatureRoundedRectangleCornerBuilder.buildCornerBezierPoints(d, d2);
    }

    private final double[] buildEvenCornerBezierPoints(double d) {
        double d2 = -(this.extendedFraction * d);
        double dSolveCubicSingle = ContinuousCurvatureRoundedRectangleCornerBuilderKt.solveCubicSingle(this.k3, this.k2, this.k1 + (8.0d * d2 * this.sin3 * this.sin), this.k0);
        double d3 = this.sin;
        double d4 = (((-0.7071067811865476d) + d3) / dSolveCubicSingle) + 0.7071067811865476d;
        double d5 = this.cos;
        double d6 = ((0.7071067811865476d - d5) / dSolveCubicSingle) + 0.2928932188134524d;
        double d7 = d4 - (this.cot * d6);
        double d8 = dSolveCubicSingle * 1.5d;
        double d9 = d7 - (((d8 * d6) * d6) / this.sin3);
        double d10 = 1.0d - d6;
        double d11 = 1.0d - d4;
        double d12 = 1.0d - d9;
        double d13 = 1.0d - d2;
        double d14 = this.cos2 - this.sin2;
        double dSqrt = (Math.sqrt((d14 * d14) - ((4.0d * d8) * (-(((d11 - d6) * d5) - (d3 * (d10 - d4)))))) + (-d14)) / (d8 * 2.0d);
        double d15 = this.cos;
        double d16 = this.sin;
        return new double[]{d2, 0.0d, d9, 0.0d, d7, 0.0d, d4, d6, (dSqrt * d15) + d4, (dSqrt * d16) + d6, d10 - (d16 * dSqrt), d11 - (dSqrt * d15), d10, d11, 1.0d, 1.0d - d7, 1.0d, d12, 1.0d, d13};
    }

    public static /* synthetic */ double[] buildEvenCornerBezierPoints$default(ContinuousCurvatureRoundedRectangleCornerBuilder continuousCurvatureRoundedRectangleCornerBuilder, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = 1.0d;
        }
        return continuousCurvatureRoundedRectangleCornerBuilder.buildEvenCornerBezierPoints(d);
    }

    private final double[] buildUnevenCornerBezierPoints(double d, double d2) {
        double d3 = this.extendedFraction;
        double d4 = -(d3 * d);
        double dSolveCubicSingle = ContinuousCurvatureRoundedRectangleCornerBuilderKt.solveCubicSingle(this.k3, this.k2, this.k1 + (d4 * 8.0d * this.sin3 * this.sin), this.k0);
        double d5 = -(d3 * d2);
        double dSolveCubicSingle2 = ContinuousCurvatureRoundedRectangleCornerBuilderKt.solveCubicSingle(this.k3, this.k2, this.k1 + (d5 * 8.0d * this.sin3 * this.sin), this.k0);
        double d6 = this.sin;
        double d7 = ((d6 - 0.7071067811865476d) / dSolveCubicSingle) + 0.7071067811865476d;
        double d8 = this.cos;
        double d9 = ((0.7071067811865476d - d8) / dSolveCubicSingle) + 0.2928932188134524d;
        double d10 = this.cot;
        double d11 = d7 - (d9 * d10);
        double d12 = dSolveCubicSingle * 1.5d;
        double d13 = this.sin3;
        double d14 = d11 - (((d12 * d9) * d9) / d13);
        double d15 = ((d6 - 0.7071067811865476d) / dSolveCubicSingle2) + 0.7071067811865476d;
        double d16 = ((0.7071067811865476d - d8) / dSolveCubicSingle2) + 0.2928932188134524d;
        double d17 = d15 - (d10 * d16);
        double d18 = dSolveCubicSingle2 * 1.5d;
        double d19 = d17 - (((d18 * d16) * d16) / d13);
        double d20 = 1.0d - d16;
        double d21 = 1.0d - d15;
        double d22 = 1.0d - d19;
        double d23 = 1.0d - d5;
        double d24 = this.cos2 - this.sin2;
        double d25 = d20 - d7;
        double d26 = d21 - d9;
        double d27 = -((d8 * d26) - (d6 * d25));
        double d28 = (d6 * d26) - (d8 * d25);
        double d29 = d12 * d18 * d18;
        double dSolveDepressedQuarticSingle = ContinuousCurvatureRoundedRectangleCornerBuilderKt.solveDepressedQuarticSingle((d28 / d18) * 2.0d, ((d24 * d24) * d24) / d29, (((d27 * d24) * d24) + ((d12 * d28) * d28)) / d29);
        double d30 = ((-d28) - ((d18 * dSolveDepressedQuarticSingle) * dSolveDepressedQuarticSingle)) / d24;
        double d31 = this.cos;
        double d32 = this.sin;
        return new double[]{d4, 0.0d, d14, 0.0d, d11, 0.0d, d7, d9, (d30 * d31) + d7, (d30 * d32) + d9, d20 - (dSolveDepressedQuarticSingle * d32), d21 - (d31 * dSolveDepressedQuarticSingle), d20, d21, 1.0d, 1.0d - d17, 1.0d, d22, 1.0d, d23};
    }

    public static /* synthetic */ double[] buildUnevenCornerBezierPoints$default(ContinuousCurvatureRoundedRectangleCornerBuilder continuousCurvatureRoundedRectangleCornerBuilder, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = 1.0d;
        }
        if ((i & 2) != 0) {
            d2 = 1.0d;
        }
        return continuousCurvatureRoundedRectangleCornerBuilder.buildUnevenCornerBezierPoints(d, d2);
    }

    public static /* synthetic */ double[] getCornerBezierPoints$default(ContinuousCurvatureRoundedRectangleCornerBuilder continuousCurvatureRoundedRectangleCornerBuilder, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = 1.0d;
        }
        if ((i & 2) != 0) {
            d2 = 1.0d;
        }
        return continuousCurvatureRoundedRectangleCornerBuilder.getCornerBezierPoints(d, d2);
    }

    public final double getArcFraction() {
        return this.arcFraction;
    }

    public final double[] getCornerBezierPoints(double d, double d2) {
        char c;
        char c2 = 1;
        if (d == 0.0d) {
            c = 0;
        } else {
            if (d != 1.0d) {
                return buildCornerBezierPoints(d, d2);
            }
            c = 1;
        }
        if (d2 == 0.0d) {
            c2 = 0;
        } else if (d2 != 1.0d) {
            return buildCornerBezierPoints(d, d2);
        }
        return this.cache[c][c2];
    }

    public final double getExtendedFraction() {
        return this.extendedFraction;
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ContinuousCurvatureRoundedRectangleCornerBuilder getDefault() {
            return ContinuousCurvatureRoundedRectangleCornerBuilder.Default;
        }

        private Companion() {
        }
    }

    public ContinuousCurvatureRoundedRectangleCornerBuilder() {
        this(0.0d, 0.0d, 3, null);
    }

    public /* synthetic */ ContinuousCurvatureRoundedRectangleCornerBuilder(double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.6666666666666666d : d, (i & 2) != 0 ? 0.5d : d2);
    }
}
