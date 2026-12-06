package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bp6 {
    public final cp6 a;
    public final me0 b;

    public bp6(cp6 cp6Var, me0 me0Var) {
        this.a = cp6Var;
        this.b = me0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bp6.class == obj.getClass()) {
            bp6 bp6Var = (bp6) obj;
            return ua3.m(this.a, bp6Var.a) && this.b == bp6Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
