package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ql0 extends re4 implements g96 {
    public final sf2 a;

    public ql0(sf2 sf2Var) {
        this.a = sf2Var;
    }

    @Override // defpackage.g96
    public final f96 c() {
        f96 f96Var = new f96();
        f96Var.n = false;
        f96Var.o = true;
        this.a.invoke(f96Var);
        return f96Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        return new py0(this.a, false, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ql0) {
            return this.a == ((ql0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "clearAndSetSemantics";
        h96.a(o73Var, c());
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ((py0) le4Var).n = this.a;
    }
}
