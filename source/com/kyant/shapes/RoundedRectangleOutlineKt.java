package com.kyant.shapes;

import defpackage.a05;
import defpackage.cz5;
import defpackage.en6;
import defpackage.n45;
import defpackage.tr5;
import defpackage.wg;
import defpackage.xz4;
import defpackage.yz4;
import defpackage.zg;
import defpackage.zz4;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RoundedRectangleOutlineKt {
    /* JADX INFO: renamed from: continuousCurvatureRoundedRectanglePath-LjSzlW0, reason: not valid java name */
    private static final n45 m137continuousCurvatureRoundedRectanglePathLjSzlW0(long j, float f, float f2, float f3, float f4, n45 n45Var) {
        n45 n45VarA;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (n45Var != null) {
            ((wg) n45Var).i();
            n45VarA = n45Var;
        } else {
            n45VarA = zg.a();
        }
        ContinuousCurvatureRoundedRectangleCornerBuilder continuousCurvatureRoundedRectangleCornerBuilder = ContinuousCurvatureRoundedRectangleCornerBuilder.Companion.getDefault();
        double d = fIntBitsToFloat;
        double d2 = fIntBitsToFloat2;
        double d3 = f2;
        double d4 = d * 0.5d;
        double d5 = (d4 - d3) / d3;
        if (d5 < 0.0d) {
            d5 = 0.0d;
        }
        if (d5 > 1.0d) {
            d5 = 1.0d;
        }
        double d6 = 0.5d * d2;
        double d7 = (d6 - d3) / d3;
        if (d7 < 0.0d) {
            d7 = 0.0d;
        }
        double[] cornerBezierPoints = continuousCurvatureRoundedRectangleCornerBuilder.getCornerBezierPoints(d5, d7 > 1.0d ? 1.0d : d7);
        if (cornerBezierPoints.length < 20) {
            return n45VarA;
        }
        double d8 = d - d3;
        wg wgVar = (wg) n45VarA;
        wgVar.f((float) ((cornerBezierPoints[0] * d3) + d8), (float) ((cornerBezierPoints[1] * d3) + 0.0d));
        n45 n45Var2 = n45VarA;
        wgVar.c((float) ((cornerBezierPoints[2] * d3) + d8), (float) ((cornerBezierPoints[3] * d3) + 0.0d), (float) ((cornerBezierPoints[4] * d3) + d8), (float) ((cornerBezierPoints[5] * d3) + 0.0d), (float) ((cornerBezierPoints[6] * d3) + d8), (float) ((cornerBezierPoints[7] * d3) + 0.0d));
        wgVar.c((float) ((cornerBezierPoints[8] * d3) + d8), (float) ((cornerBezierPoints[9] * d3) + 0.0d), (float) ((cornerBezierPoints[10] * d3) + d8), (float) ((cornerBezierPoints[11] * d3) + 0.0d), (float) ((cornerBezierPoints[12] * d3) + d8), (float) ((cornerBezierPoints[13] * d3) + 0.0d));
        wgVar.c((float) ((cornerBezierPoints[14] * d3) + d8), (float) ((cornerBezierPoints[15] * d3) + 0.0d), (float) ((cornerBezierPoints[16] * d3) + d8), (float) ((cornerBezierPoints[17] * d3) + 0.0d), (float) ((cornerBezierPoints[18] * d3) + d8), (float) ((cornerBezierPoints[19] * d3) + 0.0d));
        double d9 = f3;
        double d10 = (d4 - d9) / d9;
        if (d10 < 0.0d) {
            d10 = 0.0d;
        }
        if (d10 > 1.0d) {
            d10 = 1.0d;
        }
        double d11 = (d6 - d9) / d9;
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        double[] cornerBezierPoints2 = continuousCurvatureRoundedRectangleCornerBuilder.getCornerBezierPoints(d10, d11 > 1.0d ? 1.0d : d11);
        if (cornerBezierPoints2.length < 20) {
            return n45Var2;
        }
        double d12 = d - d9;
        wgVar.e((float) ((cornerBezierPoints2[18] * d9) + d12), (float) (d2 - (cornerBezierPoints2[19] * d9)));
        wgVar.c((float) ((cornerBezierPoints2[16] * d9) + d12), (float) (d2 - (cornerBezierPoints2[17] * d9)), (float) ((cornerBezierPoints2[14] * d9) + d12), (float) (d2 - (cornerBezierPoints2[15] * d9)), (float) ((cornerBezierPoints2[12] * d9) + d12), (float) (d2 - (cornerBezierPoints2[13] * d9)));
        wgVar.c((float) ((cornerBezierPoints2[10] * d9) + d12), (float) (d2 - (cornerBezierPoints2[11] * d9)), (float) ((cornerBezierPoints2[8] * d9) + d12), (float) (d2 - (cornerBezierPoints2[9] * d9)), (float) ((cornerBezierPoints2[6] * d9) + d12), (float) (d2 - (cornerBezierPoints2[7] * d9)));
        wgVar.c((float) ((cornerBezierPoints2[4] * d9) + d12), (float) (d2 - (cornerBezierPoints2[5] * d9)), (float) ((cornerBezierPoints2[2] * d9) + d12), (float) (d2 - (cornerBezierPoints2[3] * d9)), (float) ((cornerBezierPoints2[0] * d9) + d12), (float) (d2 - (cornerBezierPoints2[1] * d9)));
        double d13 = f4;
        double d14 = (d4 - d13) / d13;
        if (d14 < 0.0d) {
            d14 = 0.0d;
        }
        if (d14 > 1.0d) {
            d14 = 1.0d;
        }
        double d15 = (d6 - d13) / d13;
        if (d15 < 0.0d) {
            d15 = 0.0d;
        }
        if (d15 > 1.0d) {
            d15 = 1.0d;
        }
        double[] cornerBezierPoints3 = continuousCurvatureRoundedRectangleCornerBuilder.getCornerBezierPoints(d14, d15);
        if (cornerBezierPoints3.length < 20) {
            return n45Var2;
        }
        wgVar.e((float) (d13 - (cornerBezierPoints3[0] * d13)), (float) (d2 - (cornerBezierPoints3[1] * d13)));
        wgVar.c((float) (d13 - (cornerBezierPoints3[2] * d13)), (float) (d2 - (cornerBezierPoints3[3] * d13)), (float) (d13 - (cornerBezierPoints3[4] * d13)), (float) (d2 - (cornerBezierPoints3[5] * d13)), (float) (d13 - (cornerBezierPoints3[6] * d13)), (float) (d2 - (cornerBezierPoints3[7] * d13)));
        wgVar.c((float) (d13 - (cornerBezierPoints3[8] * d13)), (float) (d2 - (cornerBezierPoints3[9] * d13)), (float) (d13 - (cornerBezierPoints3[10] * d13)), (float) (d2 - (cornerBezierPoints3[11] * d13)), (float) (d13 - (cornerBezierPoints3[12] * d13)), (float) (d2 - (cornerBezierPoints3[13] * d13)));
        wgVar.c((float) (d13 - (cornerBezierPoints3[14] * d13)), (float) (d2 - (cornerBezierPoints3[15] * d13)), (float) (d13 - (cornerBezierPoints3[16] * d13)), (float) (d2 - (cornerBezierPoints3[17] * d13)), (float) (d13 - (cornerBezierPoints3[18] * d13)), (float) (d2 - (cornerBezierPoints3[19] * d13)));
        double d16 = f;
        double d17 = (d4 - d16) / d16;
        if (d17 < 0.0d) {
            d17 = 0.0d;
        }
        if (d17 > 1.0d) {
            d17 = 1.0d;
        }
        double d18 = (d6 - d16) / d16;
        if (d18 < 0.0d) {
            d18 = 0.0d;
        }
        if (d18 > 1.0d) {
            d18 = 1.0d;
        }
        double[] cornerBezierPoints4 = continuousCurvatureRoundedRectangleCornerBuilder.getCornerBezierPoints(d17, d18);
        if (cornerBezierPoints4.length < 20) {
            return n45Var2;
        }
        wgVar.e((float) (d16 - (cornerBezierPoints4[18] * d16)), (float) ((cornerBezierPoints4[19] * d16) + 0.0d));
        wgVar.c((float) (d16 - (cornerBezierPoints4[16] * d16)), (float) ((cornerBezierPoints4[17] * d16) + 0.0d), (float) (d16 - (cornerBezierPoints4[14] * d16)), (float) ((cornerBezierPoints4[15] * d16) + 0.0d), (float) (d16 - (cornerBezierPoints4[12] * d16)), (float) ((cornerBezierPoints4[13] * d16) + 0.0d));
        wgVar.c((float) (d16 - (cornerBezierPoints4[10] * d16)), (float) ((cornerBezierPoints4[11] * d16) + 0.0d), (float) (d16 - (cornerBezierPoints4[8] * d16)), (float) ((cornerBezierPoints4[9] * d16) + 0.0d), (float) (d16 - (cornerBezierPoints4[6] * d16)), (float) ((cornerBezierPoints4[7] * d16) + 0.0d));
        wgVar.c((float) (d16 - (cornerBezierPoints4[4] * d16)), (float) ((cornerBezierPoints4[5] * d16) + 0.0d), (float) (d16 - (cornerBezierPoints4[2] * d16)), (float) ((cornerBezierPoints4[3] * d16) + 0.0d), (float) (d16 - (cornerBezierPoints4[0] * d16)), (float) ((cornerBezierPoints4[1] * d16) + 0.0d));
        wgVar.a.close();
        return n45Var2;
    }

    /* JADX INFO: renamed from: continuousCurvatureRoundedRectanglePath-LjSzlW0$default, reason: not valid java name */
    public static /* synthetic */ n45 m138continuousCurvatureRoundedRectanglePathLjSzlW0$default(long j, float f, float f2, float f3, float f4, n45 n45Var, int i, Object obj) {
        if ((i & 32) != 0) {
            n45Var = null;
        }
        return m137continuousCurvatureRoundedRectanglePathLjSzlW0(j, f, f2, f3, f4, n45Var);
    }

    /* JADX INFO: renamed from: continuousCurvatureRoundedRectanglePath-Pq9zytI, reason: not valid java name */
    private static final n45 m139continuousCurvatureRoundedRectanglePathPq9zytI(long j, float f, n45 n45Var) {
        n45 n45VarA;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (n45Var != null) {
            ((wg) n45Var).i();
            n45VarA = n45Var;
        } else {
            n45VarA = zg.a();
        }
        ContinuousCurvatureRoundedRectangleCornerBuilder continuousCurvatureRoundedRectangleCornerBuilder = ContinuousCurvatureRoundedRectangleCornerBuilder.Companion.getDefault();
        double d = fIntBitsToFloat;
        double d2 = fIntBitsToFloat2;
        double d3 = f;
        double d4 = ((d * 0.5d) - d3) / d3;
        if (d4 < 0.0d) {
            d4 = 0.0d;
        }
        if (d4 > 1.0d) {
            d4 = 1.0d;
        }
        double d5 = ((0.5d * d2) - d3) / d3;
        if (d5 < 0.0d) {
            d5 = 0.0d;
        }
        double[] cornerBezierPoints = continuousCurvatureRoundedRectangleCornerBuilder.getCornerBezierPoints(d4, d5 <= 1.0d ? d5 : 1.0d);
        if (cornerBezierPoints.length >= 20) {
            double d6 = d - d3;
            wg wgVar = (wg) n45VarA;
            wgVar.f((float) ((cornerBezierPoints[0] * d3) + d6), (float) ((cornerBezierPoints[1] * d3) + 0.0d));
            wgVar.c((float) ((cornerBezierPoints[2] * d3) + d6), (float) ((cornerBezierPoints[3] * d3) + 0.0d), (float) ((cornerBezierPoints[4] * d3) + d6), (float) ((cornerBezierPoints[5] * d3) + 0.0d), (float) ((cornerBezierPoints[6] * d3) + d6), (float) ((cornerBezierPoints[7] * d3) + 0.0d));
            wgVar.c((float) ((cornerBezierPoints[8] * d3) + d6), (float) ((cornerBezierPoints[9] * d3) + 0.0d), (float) ((cornerBezierPoints[10] * d3) + d6), (float) ((cornerBezierPoints[11] * d3) + 0.0d), (float) ((cornerBezierPoints[12] * d3) + d6), (float) ((cornerBezierPoints[13] * d3) + 0.0d));
            wgVar.c((float) ((cornerBezierPoints[14] * d3) + d6), (float) ((cornerBezierPoints[15] * d3) + 0.0d), (float) ((cornerBezierPoints[16] * d3) + d6), (float) ((cornerBezierPoints[17] * d3) + 0.0d), (float) ((cornerBezierPoints[18] * d3) + d6), (float) ((cornerBezierPoints[19] * d3) + 0.0d));
            wgVar.e((float) ((cornerBezierPoints[18] * d3) + d6), (float) (d2 - (cornerBezierPoints[19] * d3)));
            wgVar.c((float) ((cornerBezierPoints[16] * d3) + d6), (float) (d2 - (cornerBezierPoints[17] * d3)), (float) ((cornerBezierPoints[14] * d3) + d6), (float) (d2 - (cornerBezierPoints[15] * d3)), (float) ((cornerBezierPoints[12] * d3) + d6), (float) (d2 - (cornerBezierPoints[13] * d3)));
            wgVar.c((float) ((cornerBezierPoints[10] * d3) + d6), (float) (d2 - (cornerBezierPoints[11] * d3)), (float) ((cornerBezierPoints[8] * d3) + d6), (float) (d2 - (cornerBezierPoints[9] * d3)), (float) ((cornerBezierPoints[6] * d3) + d6), (float) (d2 - (cornerBezierPoints[7] * d3)));
            wgVar.c((float) ((cornerBezierPoints[4] * d3) + d6), (float) (d2 - (cornerBezierPoints[5] * d3)), (float) ((cornerBezierPoints[2] * d3) + d6), (float) (d2 - (cornerBezierPoints[3] * d3)), (float) ((cornerBezierPoints[0] * d3) + d6), (float) (d2 - (cornerBezierPoints[1] * d3)));
            wgVar.e((float) (d3 - (cornerBezierPoints[0] * d3)), (float) (d2 - (cornerBezierPoints[1] * d3)));
            wgVar.c((float) (d3 - (cornerBezierPoints[2] * d3)), (float) (d2 - (cornerBezierPoints[3] * d3)), (float) (d3 - (cornerBezierPoints[4] * d3)), (float) (d2 - (cornerBezierPoints[5] * d3)), (float) (d3 - (cornerBezierPoints[6] * d3)), (float) (d2 - (cornerBezierPoints[7] * d3)));
            wgVar.c((float) (d3 - (cornerBezierPoints[8] * d3)), (float) (d2 - (cornerBezierPoints[9] * d3)), (float) (d3 - (cornerBezierPoints[10] * d3)), (float) (d2 - (cornerBezierPoints[11] * d3)), (float) (d3 - (cornerBezierPoints[12] * d3)), (float) (d2 - (cornerBezierPoints[13] * d3)));
            wgVar.c((float) (d3 - (cornerBezierPoints[14] * d3)), (float) (d2 - (cornerBezierPoints[15] * d3)), (float) (d3 - (cornerBezierPoints[16] * d3)), (float) (d2 - (cornerBezierPoints[17] * d3)), (float) (d3 - (cornerBezierPoints[18] * d3)), (float) (d2 - (cornerBezierPoints[19] * d3)));
            wgVar.e((float) (d3 - (cornerBezierPoints[18] * d3)), (float) ((cornerBezierPoints[19] * d3) + 0.0d));
            wgVar.c((float) (d3 - (cornerBezierPoints[16] * d3)), (float) ((cornerBezierPoints[17] * d3) + 0.0d), (float) (d3 - (cornerBezierPoints[14] * d3)), (float) ((cornerBezierPoints[15] * d3) + 0.0d), (float) (d3 - (cornerBezierPoints[12] * d3)), (float) ((cornerBezierPoints[13] * d3) + 0.0d));
            wgVar.c((float) (d3 - (cornerBezierPoints[10] * d3)), (float) ((cornerBezierPoints[11] * d3) + 0.0d), (float) (d3 - (cornerBezierPoints[8] * d3)), (float) ((cornerBezierPoints[9] * d3) + 0.0d), (float) (d3 - (cornerBezierPoints[6] * d3)), (float) ((cornerBezierPoints[7] * d3) + 0.0d));
            wgVar.c((float) (d3 - (cornerBezierPoints[4] * d3)), (float) ((cornerBezierPoints[5] * d3) + 0.0d), (float) (d3 - (cornerBezierPoints[2] * d3)), (float) ((cornerBezierPoints[3] * d3) + 0.0d), (float) (d3 - (cornerBezierPoints[0] * d3)), (float) ((cornerBezierPoints[1] * d3) + 0.0d));
            wgVar.a.close();
        }
        return n45VarA;
    }

    /* JADX INFO: renamed from: continuousCurvatureRoundedRectanglePath-Pq9zytI$default, reason: not valid java name */
    public static /* synthetic */ n45 m140continuousCurvatureRoundedRectanglePathPq9zytI$default(long j, float f, n45 n45Var, int i, Object obj) {
        if ((i & 4) != 0) {
            n45Var = null;
        }
        return m139continuousCurvatureRoundedRectanglePathPq9zytI(j, f, n45Var);
    }

    /* JADX INFO: renamed from: roundedRectangleOutline-LjSzlW0, reason: not valid java name */
    public static final a05 m141roundedRectangleOutlineLjSzlW0(long j, float f, float f2, float f3, float f4, RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fC = en6.c(j) * 0.5f;
        if (f == 0.0f && f2 == 0.0f && f3 == 0.0f && f4 == 0.0f) {
            return new yz4(new tr5(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2));
        }
        if (roundedCornerStyle != RoundedCornerStyle.Circular && (fIntBitsToFloat != fIntBitsToFloat2 || f < fC || f2 < fC || f3 < fC || f4 < fC)) {
            return new xz4(m138continuousCurvatureRoundedRectanglePathLjSzlW0$default(j, f, f2, f3, f4, null, 32, null));
        }
        return new zz4(new cz5(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L)));
    }

    /* JADX INFO: renamed from: roundedRectangleOutline-Pq9zytI, reason: not valid java name */
    public static final a05 m142roundedRectangleOutlinePq9zytI(long j, float f, RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fC = en6.c(j) * 0.5f;
        if (f == 0.0f) {
            return new yz4(new tr5(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2));
        }
        if (roundedCornerStyle != RoundedCornerStyle.Circular && (fIntBitsToFloat != fIntBitsToFloat2 || f < fC)) {
            return new xz4(m140continuousCurvatureRoundedRectanglePathPq9zytI$default(j, f, null, 4, null));
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        return new zz4(new cz5(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits));
    }
}
