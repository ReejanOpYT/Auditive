package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fv extends hv {
    public final j25 a;

    public fv(j25 j25Var) {
        this.a = j25Var;
    }

    @Override // defpackage.hv
    public final j25 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fv) && ua3.m(this.a, ((fv) obj).a);
    }

    public final int hashCode() {
        j25 j25Var = this.a;
        if (j25Var == null) {
            return 0;
        }
        return j25Var.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.a + ')';
    }
}
