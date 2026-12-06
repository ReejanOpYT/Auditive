package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class k70 extends re4 {
    public final u40 a;
    public final boolean b;

    public k70(u40 u40Var, boolean z) {
        this.a = u40Var;
        this.b = z;
    }

    @Override // defpackage.re4
    public final le4 create() {
        l70 l70Var = new l70();
        l70Var.i = this.a;
        l70Var.m = this.b;
        return l70Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        k70 k70Var = obj instanceof k70 ? (k70) obj : null;
        return k70Var != null && this.a.equals(k70Var.a) && this.b == k70Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        l70 l70Var = (l70) le4Var;
        l70Var.i = this.a;
        l70Var.m = this.b;
    }
}
