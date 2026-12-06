package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bd0 implements jc1 {
    public i90 i = nn2.u;
    public dp1 m;

    public final dp1 a(sf2 sf2Var) {
        dp1 dp1Var = new dp1();
        dp1Var.i = sf2Var;
        this.m = dp1Var;
        return dp1Var;
    }

    @Override // defpackage.jc1
    public final float getDensity() {
        return this.i.getDensity().getDensity();
    }

    @Override // defpackage.jc1
    public final float getFontScale() {
        return this.i.getDensity().getFontScale();
    }
}
