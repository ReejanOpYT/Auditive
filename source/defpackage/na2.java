package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class na2 extends sb1 implements iv4, ut0 {
    public final pa2 n;
    public kk3 o;

    public na2() {
        pa2 pa2Var = new pa2(0, new ma2(2, this, na2.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 0), 9);
        j0(pa2Var);
        this.n = pa2Var;
    }

    @Override // defpackage.iv4
    public final void onObservedReadsChanged() {
        at5 at5Var = new at5();
        y81.N(this, new md(at5Var, this, (byte) 25));
        kk3 kk3Var = (kk3) at5Var.i;
        if (this.n.o0().b()) {
            kk3 kk3Var2 = this.o;
            if (kk3Var2 != null) {
                kk3Var2.b();
            }
            if (kk3Var != null) {
                kk3Var.a();
            } else {
                kk3Var = null;
            }
            this.o = kk3Var;
        }
    }
}
