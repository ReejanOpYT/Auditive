package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class aj7 extends re4 {
    public final p62 a;

    public aj7(p62 p62Var) {
        this.a = p62Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        bj7 bj7Var = new bj7();
        bj7Var.n = this.a;
        return bj7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aj7) {
            return ((aj7) obj).a.equals(this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        bj7 bj7Var = (bj7) le4Var;
        p62 p62Var = bj7Var.n;
        p62 p62Var2 = this.a;
        if (p62Var2.equals(p62Var)) {
            return;
        }
        bj7Var.n = p62Var2;
        bj7Var.k0();
    }
}
