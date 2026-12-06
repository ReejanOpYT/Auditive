package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dn6 {
    public static final dn6 c;
    public final be1 a;
    public final be1 b;

    static {
        ae1 ae1Var = ae1.e;
        c = new dn6(ae1Var, ae1Var);
    }

    public dn6(be1 be1Var, be1 be1Var2) {
        this.a = be1Var;
        this.b = be1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dn6)) {
            return false;
        }
        dn6 dn6Var = (dn6) obj;
        return this.a.equals(dn6Var.a) && this.b.equals(dn6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ')';
    }
}
