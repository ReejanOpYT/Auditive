package defpackage;

import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface ep1 extends jc1 {
    static long F(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static void I(ep1 ep1Var, n45 n45Var, p80 p80Var, float f, ew6 ew6Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        fp1 fp1Var = ew6Var;
        if ((i & 8) != 0) {
            fp1Var = d62.a;
        }
        ep1Var.E(n45Var, p80Var, f2, fp1Var, (i & 32) != 0 ? 3 : 0);
    }

    static void O(ep1 ep1Var, long j, long j2, long j3, float f, int i) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long j4 = j2;
        ep1Var.f0(j, j4, (i & 4) != 0 ? F(ep1Var.mo153getSizeNHjbRc(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 64) != 0 ? 3 : 0);
    }

    static void R(ep1 ep1Var, long j, float f, long j2, fp1 fp1Var, int i) {
        if ((i & 4) != 0) {
            j2 = ep1Var.X();
        }
        long j3 = j2;
        if ((i & 16) != 0) {
            fp1Var = d62.a;
        }
        ep1Var.z(j, f, j3, fp1Var);
    }

    static void S(ep1 ep1Var, ag agVar, long j, long j2, long j3, float f, zn0 zn0Var, int i, int i2) {
        long height;
        if ((i2 & 4) != 0) {
            height = (((long) agVar.a.getHeight()) & 4294967295L) | (((long) agVar.a.getWidth()) << 32);
        } else {
            height = j;
        }
        ep1Var.G(agVar, 0L, height, (i2 & 8) != 0 ? 0L : j2, (i2 & 16) != 0 ? height : j3, (i2 & 32) != 0 ? 1.0f : f, (i2 & Token.CASE) != 0 ? null : zn0Var, (i2 & 512) != 0 ? 1 : i);
    }

    static void T(mi3 mi3Var, p80 p80Var, long j, long j2, long j3, fp1 fp1Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        mi3Var.c(p80Var, j4, (i & 4) != 0 ? F(mi3Var.i.mo153getSizeNHjbRc(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? d62.a : fp1Var);
    }

    static void U(mi3 mi3Var, ag agVar, p50 p50Var) {
        ef0 ef0Var = mi3Var.i;
        ef0Var.i.c.g(agVar, ef0Var.b(null, d62.a, 1.0f, p50Var, 3, 1));
    }

    static void W(ep1 ep1Var, n45 n45Var, long j, float f, fp1 fp1Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            fp1Var = d62.a;
        }
        ep1Var.f(n45Var, j, f2, fp1Var);
    }

    static void Z(ep1 ep1Var, long j, long j2, long j3, long j4, fp1 fp1Var, int i) {
        ep1Var.N(j, (i & 2) != 0 ? 0L : j2, j3, j4, (i & 16) != 0 ? d62.a : fp1Var);
    }

    static void a0(ep1 ep1Var, p80 p80Var, long j, long j2, float f, fp1 fp1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        ep1Var.H(p80Var, j3, (i2 & 4) != 0 ? F(ep1Var.mo153getSizeNHjbRc(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? d62.a : fp1Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void h0(ep1 ep1Var, long j, long j2, long j3, float f, int i, xg xgVar, int i2) {
        ep1Var.l(j, j2, j3, f, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : xgVar);
    }

    static void i0(ep1 ep1Var, p80 p80Var, long j, long j2, float f, float f2, int i) {
        int i2 = (i & 16) != 0 ? 0 : 1;
        if ((i & 64) != 0) {
            f2 = 1.0f;
        }
        ep1Var.A(p80Var, j, j2, f, i2, f2);
    }

    static void v(ep1 ep1Var, long j, float f, float f2, long j2, long j3, float f3, fp1 fp1Var, int i) {
        ep1Var.o(j, f, f2, j2, j3, (i & 64) != 0 ? 1.0f : f3, fp1Var);
    }

    void A(p80 p80Var, long j, long j2, float f, int i, float f2);

    void E(n45 n45Var, p80 p80Var, float f, fp1 fp1Var, int i);

    void G(ag agVar, long j, long j2, long j3, long j4, float f, zn0 zn0Var, int i);

    void H(p80 p80Var, long j, long j2, float f, fp1 fp1Var, int i);

    void N(long j, long j2, long j3, long j4, fp1 fp1Var);

    dm0 Q();

    default long X() {
        return ic6.j(Q().Z());
    }

    void f(n45 n45Var, long j, float f, fp1 fp1Var);

    void f0(long j, long j2, long j3, float f, int i);

    th3 getLayoutDirection();

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    default long mo153getSizeNHjbRc() {
        return Q().Z();
    }

    default void k(long j, sf2 sf2Var, tn2 tn2Var) {
        tn2Var.e(this, getLayoutDirection(), j, new dg1(this, (g32) sf2Var, (byte) 1));
    }

    void l(long j, long j2, long j3, float f, int i, xg xgVar);

    void o(long j, float f, float f2, long j2, long j3, float f3, fp1 fp1Var);

    void z(long j, float f, long j2, fp1 fp1Var);
}
