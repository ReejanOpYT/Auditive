package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ev extends hv {
    public final j25 a;
    public final xv1 b;

    public ev(j25 j25Var, xv1 xv1Var) {
        this.a = j25Var;
        this.b = xv1Var;
    }

    @Override // defpackage.hv
    public final j25 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev)) {
            return false;
        }
        ev evVar = (ev) obj;
        return ua3.m(this.a, evVar.a) && this.b.equals(evVar.b);
    }

    public final int hashCode() {
        j25 j25Var = this.a;
        return this.b.hashCode() + ((j25Var == null ? 0 : j25Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + ')';
    }
}
