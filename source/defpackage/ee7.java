package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ee7 implements n90 {
    public static final ee7 o = new ee7(new de7());
    public final int i;
    public final boolean m;
    public final boolean n;

    static {
        int i = nl7.a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
    }

    public ee7(de7 de7Var) {
        this.i = de7Var.a;
        this.m = de7Var.b;
        this.n = de7Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ee7.class == obj.getClass()) {
            ee7 ee7Var = (ee7) obj;
            if (this.i == ee7Var.i && this.m == ee7Var.m && this.n == ee7Var.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.i + 31) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0);
    }
}
