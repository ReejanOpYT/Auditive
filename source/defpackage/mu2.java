package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mu2 extends re4 {
    public final s40 a;

    public mu2(s40 s40Var) {
        this.a = s40Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        nu2 nu2Var = new nu2();
        nu2Var.i = this.a;
        return nu2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        mu2 mu2Var = obj instanceof mu2 ? (mu2) obj : null;
        if (mu2Var == null) {
            return false;
        }
        return this.a.equals(mu2Var.a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a.a);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "align";
        o73Var.b = this.a;
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ((nu2) le4Var).i = this.a;
    }
}
