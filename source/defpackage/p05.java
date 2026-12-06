package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p05 extends sb1 {
    public mb1 n;

    @Override // defpackage.le4
    public final void onAttach() {
        mb1 mb1Var;
        le4 node;
        mb1 mb1Var2 = this.n;
        if (mb1Var2 == null || (node = mb1Var2.getNode()) == null || node.isAttached()) {
            mb1Var = null;
        } else {
            mb1Var = this.n;
            mb1Var.getClass();
            j0(mb1Var);
        }
        this.n = mb1Var;
    }

    @Override // defpackage.le4
    public final void onDetach() {
        mb1 mb1Var = this.n;
        if (mb1Var != null) {
            k0(mb1Var);
        }
    }
}
