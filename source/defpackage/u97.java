package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u97 implements n90 {
    public static final r97 i = new r97();

    static {
        int i2 = nl7.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == x04.p ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i2, s97 s97Var, t97 t97Var, int i3, boolean z) {
        int i4 = f(i2, s97Var, false).n;
        if (m(i4, t97Var, 0L).A != i2) {
            return i2 + 1;
        }
        int iE = e(i4, i3, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, t97Var, 0L).z;
    }

    public int e(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == c(z)) {
                return -1;
            }
            return i2 + 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == c(z) ? a(z) : i2 + 1;
        }
        lo0.i();
        return 0;
    }

    public final boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof u97) {
                u97 u97Var = (u97) obj;
                if (u97Var.o() == o() && u97Var.h() == h()) {
                    t97 t97Var = new t97();
                    s97 s97Var = new s97();
                    t97 t97Var2 = new t97();
                    s97 s97Var2 = new s97();
                    for (int i2 = 0; i2 < o(); i2++) {
                        if (m(i2, t97Var, 0L).equals(u97Var.m(i2, t97Var2, 0L))) {
                        }
                    }
                    for (int i3 = 0; i3 < h(); i3++) {
                        if (f(i3, s97Var, true).equals(u97Var.f(i3, s97Var2, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == u97Var.a(true) && (iC = c(true)) == u97Var.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == u97Var.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public s97 f(int i2, s97 s97Var, boolean z) {
        s97Var.i(z ? 0 : null, z ? x04.p : null, 0, -9223372036854775807L, 0L, m6.q, true);
        return s97Var;
    }

    public s97 g(Object obj, s97 s97Var) {
        return f(b(obj), s97Var, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        t97 t97Var = new t97();
        s97 s97Var = new s97();
        int iO = o() + 217;
        for (int i2 = 0; i2 < o(); i2++) {
            iO = (iO * 31) + m(i2, t97Var, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i3 = 0; i3 < h(); i3++) {
            iH = (iH * 31) + f(i3, s97Var, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(t97 t97Var, s97 s97Var, int i2, long j) {
        Pair pairJ = j(t97Var, s97Var, i2, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(t97 t97Var, s97 s97Var, int i2, long j, long j2) {
        l5.h(i2, o());
        m(i2, t97Var, j2);
        if (j == -9223372036854775807L) {
            j = t97Var.x;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i3 = t97Var.z;
        f(i3, s97Var, false);
        while (i3 < t97Var.A && s97Var.p != j) {
            int i4 = i3 + 1;
            if (f(i4, s97Var, false).p > j) {
                break;
            }
            i3 = i4;
        }
        f(i3, s97Var, true);
        long jMin = j - s97Var.p;
        long j3 = s97Var.o;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = s97Var.m;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == a(z)) {
                return -1;
            }
            return i2 - 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == a(z) ? c(z) : i2 - 1;
        }
        lo0.i();
        return 0;
    }

    public Object l(int i2) {
        return x04.p;
    }

    public t97 m(int i2, t97 t97Var, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i2, t97 t97Var) {
        m(i2, t97Var, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
