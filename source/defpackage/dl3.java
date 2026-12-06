package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dl3 extends vc1 {
    public final ie2 n = new ie2();

    public dl3(sf2 sf2Var) {
        sf2Var.invoke(this);
    }

    public static /* synthetic */ void K(dl3 dl3Var, String str, ig2 ig2Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        dl3Var.J(str, null, ig2Var);
    }

    public static /* synthetic */ void M(dl3 dl3Var, int i, sf2 sf2Var, yq0 yq0Var, int i2) {
        if ((i2 & 2) != 0) {
            sf2Var = null;
        }
        dl3Var.L(i, sf2Var, lh.K, yq0Var);
    }

    public final void J(Object obj, String str, ig2 ig2Var) {
        byte b = 16;
        this.n.b(1, new cl3(obj != null ? new as1(obj, b) : null, new as1(str, b), new yq0(-857469575, true, new ug(ig2Var, (byte) 2))));
    }

    public final void L(int i, sf2 sf2Var, sf2 sf2Var2, yq0 yq0Var) {
        this.n.b(i, new cl3(sf2Var, sf2Var2, yq0Var));
    }

    @Override // defpackage.vc1
    public final ie2 n() {
        return this.n;
    }
}
