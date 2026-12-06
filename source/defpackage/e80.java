package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e80 extends le4 {
    public d80 i;

    @Override // defpackage.le4
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // defpackage.le4
    public final void onAttach() {
        d80 d80Var = this.i;
        if (d80Var != null) {
            d80Var.a.k(this);
        }
        if (d80Var != null) {
            d80Var.a.b(this);
        }
        this.i = d80Var;
    }

    @Override // defpackage.le4
    public final void onDetach() {
        d80 d80Var = this.i;
        if (d80Var != null) {
            d80Var.a.k(this);
        }
    }
}
