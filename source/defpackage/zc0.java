package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zc0 extends le4 implements iv4, i90, cp1 {
    public final bd0 i;
    public boolean m;
    public sf2 n;

    public zc0(bd0 bd0Var, sf2 sf2Var) {
        this.i = bd0Var;
        this.n = sf2Var;
        bd0Var.i = this;
    }

    @Override // defpackage.cp1
    public final void draw(sw0 sw0Var) {
        boolean z = this.m;
        bd0 bd0Var = this.i;
        if (!z) {
            bd0Var.m = null;
            y81.N(this, new md(this, bd0Var, (byte) 11));
            if (bd0Var.m == null) {
                throw oj5.c("DrawResult not defined, did you forget to call onDraw?");
            }
            this.m = true;
        }
        dp1 dp1Var = bd0Var.m;
        dp1Var.getClass();
        dp1Var.i.invoke(sw0Var);
    }

    @Override // defpackage.i90
    public final jc1 getDensity() {
        return nb1.J(this).J;
    }

    @Override // defpackage.i90
    public final th3 getLayoutDirection() {
        return nb1.J(this).K;
    }

    @Override // defpackage.i90
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public final long mo147getSizeNHjbRc() {
        return ec1.p0(nb1.H(this, 4).n);
    }

    public final void invalidateDrawCache() {
        this.m = false;
        this.i.m = null;
        y91.H(this);
    }

    @Override // defpackage.mb1, defpackage.qh5
    public final void onDensityChange() {
        invalidateDrawCache();
    }

    @Override // defpackage.le4
    public final void onDetach() {
    }

    @Override // defpackage.mb1
    public final void onLayoutDirectionChange() {
        invalidateDrawCache();
    }

    @Override // defpackage.cp1
    public final void onMeasureResultChanged() {
        invalidateDrawCache();
    }

    @Override // defpackage.iv4
    public final void onObservedReadsChanged() {
        invalidateDrawCache();
    }

    @Override // defpackage.le4
    public final void onReset() {
        super.onReset();
        invalidateDrawCache();
    }
}
