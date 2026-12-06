package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xc1 implements n90 {
    public final int i;
    public final int m;
    public final int n;
    public final String o = null;

    static {
        new c3(0).a();
        int i = nl7.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
    }

    public xc1(c3 c3Var) {
        this.i = c3Var.a;
        this.m = c3Var.b;
        this.n = c3Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc1)) {
            return false;
        }
        xc1 xc1Var = (xc1) obj;
        return this.i == xc1Var.i && this.m == xc1Var.m && this.n == xc1Var.n && nl7.a(this.o, xc1Var.o);
    }

    public final int hashCode() {
        int i = (((((527 + this.i) * 31) + this.m) * 31) + this.n) * 31;
        String str = this.o;
        return i + (str == null ? 0 : str.hashCode());
    }
}
