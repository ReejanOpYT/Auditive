package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jh7 {
    public final ll0 a;
    public final df3 b;

    public jh7(ll0 ll0Var, nh7 nh7Var) {
        this.a = ll0Var;
        this.b = nh7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jh7)) {
            return false;
        }
        df3 df3Var = this.b;
        if (df3Var == null) {
            jh7 jh7Var = (jh7) obj;
            if (jh7Var.b == null) {
                return this.a.equals(jh7Var.a);
            }
        }
        return ua3.m(df3Var, ((jh7) obj).b);
    }

    public final int hashCode() {
        df3 df3Var = this.b;
        return df3Var != null ? df3Var.hashCode() : this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.b;
        if (obj == null) {
            obj = this.a;
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
