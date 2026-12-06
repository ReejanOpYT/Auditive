package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dq extends re4 implements g96 {
    public final boolean a;
    public final sf2 b;

    public dq(sf2 sf2Var, boolean z) {
        this.a = z;
        this.b = sf2Var;
    }

    @Override // defpackage.g96
    public final f96 c() {
        f96 f96Var = new f96();
        f96Var.n = this.a;
        this.b.invoke(f96Var);
        return f96Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        return new py0(this.b, this.a, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq)) {
            return false;
        }
        dq dqVar = (dq) obj;
        return this.a == dqVar.a && this.b == dqVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "semantics";
        o73Var.c.c(Boolean.valueOf(this.a), "mergeDescendants");
        h96.a(o73Var, c());
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        py0 py0Var = (py0) le4Var;
        py0Var.i = this.a;
        py0Var.n = this.b;
    }
}
