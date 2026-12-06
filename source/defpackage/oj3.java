package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oj3 extends le4 implements ci3 {
    public static final mj3 o = new mj3();
    public pj3 i;
    public a80 m;
    public pz4 n;

    public final boolean j0(kj3 kj3Var, int i) {
        if (i != 5 && i != 6) {
            if (i == 3 || i == 4) {
                if (this.n != pz4.i) {
                }
            } else if (i != 1 && i != 2) {
                ed0.l("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (k0(i) ? kj3Var.a > 0 : kj3Var.b < this.i.a() - 1) {
                return true;
            }
        } else if (this.n != pz4.m) {
            if (k0(i)) {
            }
        }
        return false;
    }

    public final boolean k0(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 5) {
            return false;
        }
        if (i == 6) {
            return true;
        }
        if (i == 3) {
            int iOrdinal = nb1.J(this).K.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 1) {
                return true;
            }
            ed0.b();
            return false;
        }
        if (i != 4) {
            ed0.l("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int iOrdinal2 = nb1.J(this).K.ordinal();
        if (iOrdinal2 == 0) {
            return true;
        }
        if (iOrdinal2 == 1) {
            return false;
        }
        ed0.b();
        return false;
    }

    @Override // defpackage.ci3
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final e24 mo20measure3p2s80s(f24 f24Var, z14 z14Var, long j) {
        a75 a75VarT = z14Var.t(j);
        return f24Var.y(a75VarT.i, a75VarT.m, qt1.i, new rd(a75VarT, (byte) 8));
    }
}
