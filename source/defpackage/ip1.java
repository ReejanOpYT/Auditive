package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class ip1 extends re4 {
    public final sf2 a;

    public ip1(sf2 sf2Var) {
        this.a = sf2Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        return new zc0(new bd0(), this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ip1) {
            return this.a == ((ip1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "drawWithCache";
        o73Var.c.c(this.a, "onBuildDrawCache");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        zc0 zc0Var = (zc0) le4Var;
        zc0Var.n = this.a;
        zc0Var.invalidateDrawCache();
    }
}
