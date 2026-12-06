package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l45 implements Comparable {
    public static final String m;
    public final zb0 i;

    static {
        String str = File.separator;
        str.getClass();
        m = str;
    }

    public l45(zb0 zb0Var) {
        zb0Var.getClass();
        this.i = zb0Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iC = e.c(this);
        zb0 zb0Var = this.i;
        if (iC == -1) {
            iC = 0;
        } else if (iC < zb0Var.d() && zb0Var.i(iC) == 92) {
            iC++;
        }
        int iD = zb0Var.d();
        int i = iC;
        while (iC < iD) {
            if (zb0Var.i(iC) == 47 || zb0Var.i(iC) == 92) {
                arrayList.add(zb0Var.n(i, iC));
                i = iC + 1;
            }
            iC++;
        }
        if (i < zb0Var.d()) {
            arrayList.add(zb0Var.n(i, zb0Var.d()));
        }
        return arrayList;
    }

    public final String b() {
        zb0 zb0Var = e.a;
        zb0 zb0VarO = this.i;
        int iK = zb0.k(zb0VarO, zb0Var);
        if (iK == -1) {
            iK = zb0.k(zb0VarO, e.b);
        }
        if (iK != -1) {
            zb0VarO = zb0.o(zb0VarO, iK + 1, 0, 2);
        } else if (f() != null && zb0VarO.d() == 2) {
            zb0VarO = zb0.o;
        }
        return zb0VarO.q();
    }

    public final l45 c() {
        zb0 zb0Var = e.d;
        zb0 zb0Var2 = this.i;
        if (ua3.m(zb0Var2, zb0Var)) {
            return null;
        }
        zb0 zb0Var3 = e.a;
        if (ua3.m(zb0Var2, zb0Var3)) {
            return null;
        }
        zb0 zb0Var4 = e.b;
        if (ua3.m(zb0Var2, zb0Var4)) {
            return null;
        }
        zb0 zb0Var5 = e.e;
        zb0Var2.getClass();
        zb0Var5.getClass();
        int iD = zb0Var2.d();
        byte[] bArr = zb0Var5.i;
        if (zb0Var2.m(iD - bArr.length, zb0Var5, bArr.length) && (zb0Var2.d() == 2 || zb0Var2.m(zb0Var2.d() - 3, zb0Var3, 1) || zb0Var2.m(zb0Var2.d() - 3, zb0Var4, 1))) {
            return null;
        }
        int iK = zb0.k(zb0Var2, zb0Var3);
        if (iK == -1) {
            iK = zb0.k(zb0Var2, zb0Var4);
        }
        if (iK == 2 && f() != null) {
            if (zb0Var2.d() == 3) {
                return null;
            }
            return new l45(zb0.o(zb0Var2, 0, 3, 1));
        }
        if (iK == 1) {
            zb0Var4.getClass();
            if (zb0Var2.m(0, zb0Var4, zb0Var4.d())) {
                return null;
            }
        }
        if (iK != -1 || f() == null) {
            if (iK == -1) {
                return new l45(zb0Var);
            }
            return iK == 0 ? new l45(zb0.o(zb0Var2, 0, 1, 1)) : new l45(zb0.o(zb0Var2, 0, iK, 1));
        }
        if (zb0Var2.d() == 2) {
            return null;
        }
        return new l45(zb0.o(zb0Var2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        l45 l45Var = (l45) obj;
        l45Var.getClass();
        return this.i.compareTo(l45Var.i);
    }

    public final l45 d(l45 l45Var) {
        l45Var.getClass();
        zb0 zb0Var = l45Var.i;
        int iC = e.c(this);
        zb0 zb0Var2 = this.i;
        l45 l45Var2 = iC == -1 ? null : new l45(zb0Var2.n(0, iC));
        int iC2 = e.c(l45Var);
        if (!ua3.m(l45Var2, iC2 == -1 ? null : new l45(zb0Var.n(0, iC2)))) {
            cr4.p("Paths of different roots cannot be relative to each other: ", this, " and ", l45Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = l45Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && ua3.m(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && zb0Var2.d() == zb0Var.d()) {
            return b98.i(".", false);
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(e.e) != -1) {
            cr4.p("Impossible relative path to resolve: ", this, " and ", l45Var);
            return null;
        }
        t80 t80Var = new t80();
        zb0 zb0VarB = e.b(l45Var);
        if (zb0VarB == null && (zb0VarB = e.b(this)) == null) {
            zb0VarB = e.f(m);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            t80Var.S(e.e);
            t80Var.S(zb0VarB);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            t80Var.S((zb0) arrayListA.get(i));
            t80Var.S(zb0VarB);
            i++;
        }
        return e.d(t80Var, false);
    }

    public final l45 e(String str) {
        str.getClass();
        t80 t80Var = new t80();
        t80Var.h0(str);
        return e.a(this, e.d(t80Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l45) && ua3.m(((l45) obj).i, this.i);
    }

    public final Character f() {
        zb0 zb0Var = e.a;
        zb0 zb0Var2 = this.i;
        if (zb0.g(zb0Var2, zb0Var) != -1 || zb0Var2.d() < 2 || zb0Var2.i(1) != 58) {
            return null;
        }
        char cI = (char) zb0Var2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final File toFile() {
        return new File(this.i.q());
    }

    public final String toString() {
        return this.i.q();
    }
}
