package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class of3 extends re4 {
    public final sf2 a;
    public final sf2 b;

    public of3(sf2 sf2Var, sf2 sf2Var2) {
        this.a = sf2Var;
        this.b = sf2Var2;
    }

    @Override // defpackage.re4
    public final le4 create() {
        qf3 qf3Var = new qf3();
        qf3Var.i = this.a;
        qf3Var.m = this.b;
        return qf3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of3)) {
            return false;
        }
        of3 of3Var = (of3) obj;
        return this.a == of3Var.a && this.b == of3Var.b;
    }

    public final int hashCode() {
        sf2 sf2Var = this.a;
        int iHashCode = (sf2Var != null ? sf2Var.hashCode() : 0) * 31;
        sf2 sf2Var2 = this.b;
        return iHashCode + (sf2Var2 != null ? sf2Var2.hashCode() : 0);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        sr srVar = o73Var.c;
        sf2 sf2Var = this.a;
        if (sf2Var != null) {
            o73Var.a = "onKeyEvent";
            srVar.c(sf2Var, "onKeyEvent");
        }
        sf2 sf2Var2 = this.b;
        if (sf2Var2 != null) {
            o73Var.a = "onPreviewKeyEvent";
            srVar.c(sf2Var2, "onPreviewKeyEvent");
        }
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        qf3 qf3Var = (qf3) le4Var;
        qf3Var.i = this.a;
        qf3Var.m = this.b;
    }
}
