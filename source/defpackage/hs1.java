package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hs1 {
    public static final dh7 a;
    public static final dh7 b;
    public static final dh7 c;

    static {
        t11 t11Var = new t11(0.4f, 0.0f, 0.6f, 1.0f);
        a = new dh7(120, 0, nr1.a);
        b = new dh7(150, 0, t11Var);
        c = new dh7(120, 0, t11Var);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
      0x0009: PHI (r1v3 dh7) = (r1v0 dh7), (r1v0 dh7), (r1v0 dh7), (r1v4 dh7), (r1v4 dh7), (r1v4 dh7), (r1v4 dh7) binds: [B:19:0x0022, B:22:0x0027, B:28:0x0033, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object a(uj ujVar, float f, m83 m83Var, m83 m83Var2, uy6 uy6Var) {
        dh7 dh7Var;
        dh7 dh7Var2 = null;
        if (m83Var2 != null) {
            boolean z = m83Var2 instanceof ck5;
            dh7Var = a;
            if (z || (m83Var2 instanceof vn1) || (m83Var2 instanceof wu2) || (m83Var2 instanceof u92)) {
                dh7Var2 = dh7Var;
            }
        } else if (m83Var != null) {
            boolean z2 = m83Var instanceof ck5;
            dh7Var = b;
            if (z2 || (m83Var instanceof vn1)) {
                dh7Var2 = dh7Var;
            } else if (m83Var instanceof wu2) {
                dh7Var2 = c;
            } else if (m83Var instanceof u92) {
                dh7Var2 = dh7Var;
            }
        }
        dh7 dh7Var3 = dh7Var2;
        vz0 vz0Var = vz0.i;
        if (dh7Var3 != null) {
            Object objA = uj.a(ujVar, new hm1(f), dh7Var3, null, uy6Var, 12);
            if (objA == vz0Var) {
                return objA;
            }
        } else {
            Object objF = ujVar.f(uy6Var, new hm1(f));
            if (objF == vz0Var) {
                return objF;
            }
        }
        return Unit.a;
    }
}
