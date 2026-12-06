package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class uh3 extends re4 {
    public final ig2 a;

    public uh3(ig2 ig2Var) {
        this.a = ig2Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        bi3 bi3Var = new bi3();
        bi3Var.i = this.a;
        return bi3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uh3) {
            return this.a == ((uh3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "layout";
        o73Var.c.c(this.a, "measure");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ((bi3) le4Var).i = this.a;
    }
}
