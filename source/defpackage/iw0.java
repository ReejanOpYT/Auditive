package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class iw0 extends re4 {
    public final sf2 a;

    public iw0(sf2 sf2Var) {
        this.a = sf2Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        jw0 jw0Var = new jw0();
        jw0Var.n = this.a;
        return jw0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iw0) && ((iw0) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        jw0 jw0Var = (jw0) le4Var;
        sf2 sf2Var = jw0Var.n;
        sf2 sf2Var2 = this.a;
        if (sf2Var2 != sf2Var) {
            jw0Var.n = sf2Var2;
            jw0Var.k0();
        }
    }
}
