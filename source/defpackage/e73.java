package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e73 extends le4 implements uf7 {
    public bs7 i;
    public bs7 m;

    public e73() {
        p62 p62Var = vx4.n0;
        this.i = p62Var;
        this.m = p62Var;
    }

    @Override // defpackage.uf7
    public final Object h() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    public abstract bs7 j0(bs7 bs7Var);

    public void k0() {
        this.m = j0(this.i);
        dk6.r(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new d73(this, (byte) 0));
    }

    @Override // defpackage.le4
    public void onAttach() {
        dk6.p(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new d73(this, (byte) 1));
        k0();
        super.onAttach();
    }

    @Override // defpackage.le4
    public void onDetach() {
        this.m = this.i;
        dk6.r(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new d73(this, (byte) 0));
    }

    @Override // defpackage.le4
    public final void onReset() {
        super.onReset();
        this.i = vx4.n0;
    }
}
