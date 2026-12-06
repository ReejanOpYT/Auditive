package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cp4 {
    public final qq4 a;
    public final boolean b;
    public final Object c;

    public cp4(qq4 qq4Var, String str, boolean z) {
        if (z && str == null) {
            b54.d(qq4Var.b(), " has null value but is not nullable.", "Argument with type ");
            throw null;
        }
        this.a = qq4Var;
        this.c = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !cp4.class.equals(obj.getClass())) {
            return false;
        }
        cp4 cp4Var = (cp4) obj;
        if (this.b != cp4Var.b || !this.a.equals(cp4Var.a)) {
            return false;
        }
        Object obj2 = cp4Var.c;
        Object obj3 = this.c;
        if (obj3 != null) {
            return obj3.equals(obj2);
        }
        return obj2 == null;
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 961) + (this.b ? 1 : 0)) * 31;
        Object obj = this.c;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(cp4.class.getSimpleName());
        sb.append(" Type: " + this.a);
        sb.append(" Nullable: false");
        if (this.b) {
            sb.append(" DefaultValue: " + this.c);
        }
        return sb.toString();
    }
}
