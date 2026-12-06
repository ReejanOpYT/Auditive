package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rp5 implements gu6, r72, vg2 {
    public final /* synthetic */ iu6 i;
    private final fc3 job;

    public rp5(iu6 iu6Var, rt6 rt6Var) {
        this.i = iu6Var;
        this.job = rt6Var;
    }

    @Override // defpackage.vg2
    public final r72 a(lz0 lz0Var, int i, v80 v80Var) {
        return (((i < 0 || i >= 2) && i != -2) || v80Var != v80.m) ? m35.o(this, lz0Var, i, v80Var) : this;
    }

    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        this.i.collect(s72Var, cy0Var);
        return vz0.i;
    }

    @Override // defpackage.gu6
    public final Object getValue() {
        return this.i.getValue();
    }
}
