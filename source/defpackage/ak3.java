package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ak3 {
    public final a16 a;
    public final i12 b;
    public final jm4 c;

    public ak3(a16 a16Var, i12 i12Var) {
        this.a = a16Var;
        this.b = i12Var;
        long[] jArr = p26.a;
        this.c = new jm4();
    }

    public final gg2 a(Object obj, int i, Object obj2) {
        jm4 jm4Var = this.c;
        zj3 zj3Var = (zj3) jm4Var.g(obj);
        byte b = 7;
        if (zj3Var != null && zj3Var.c == i && ua3.m(zj3Var.b, obj2)) {
            yq0 yq0Var = zj3Var.d;
            if (yq0Var != null) {
                return yq0Var;
            }
            yq0 yq0Var2 = new yq0(818252804, true, new ij2(zj3Var.e, zj3Var, b));
            zj3Var.d = yq0Var2;
            return yq0Var2;
        }
        zj3 zj3Var2 = new zj3(this, i, obj, obj2);
        jm4Var.m(obj, zj3Var2);
        yq0 yq0Var3 = zj3Var2.d;
        if (yq0Var3 != null) {
            return yq0Var3;
        }
        yq0 yq0Var4 = new yq0(818252804, true, new ij2(this, zj3Var2, b));
        zj3Var2.d = yq0Var4;
        return yq0Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        zj3 zj3Var = (zj3) this.c.g(obj);
        if (zj3Var != null) {
            return zj3Var.b;
        }
        bk3 bk3Var = (bk3) this.b.b();
        int iE = bk3Var.e(obj);
        if (iE != -1) {
            return bk3Var.d(iE);
        }
        return null;
    }
}
