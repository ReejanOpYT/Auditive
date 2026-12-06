package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class hw6 extends re4 {
    public final qf2 a;

    public hw6(qf2 qf2Var) {
        this.a = qf2Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        return new iw6(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hw6) {
            return this.a == ((hw6) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "stylusHandwriting";
        o73Var.c.c(this.a, "onHandwritingSlopExceeded");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ((iw6) le4Var).n = this.a;
    }
}
