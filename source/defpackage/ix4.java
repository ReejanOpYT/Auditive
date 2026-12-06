package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class ix4 extends re4 {
    public final sf2 a;

    public ix4(sf2 sf2Var) {
        this.a = sf2Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        jx4 jx4Var = new jx4();
        jx4Var.i = this.a;
        return jx4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ix4) {
            return this.a == ((ix4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "onGloballyPositioned";
        o73Var.c.c(this.a, "onGloballyPositioned");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ((jx4) le4Var).i = this.a;
    }
}
