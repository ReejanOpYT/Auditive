package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class py0 extends le4 implements i96 {
    public boolean i;
    public final boolean m;
    public sf2 n;

    public py0(sf2 sf2Var, boolean z, boolean z2) {
        this.i = z;
        this.m = z2;
        this.n = sf2Var;
    }

    @Override // defpackage.i96
    public final void e0(s96 s96Var) {
        this.n.invoke(s96Var);
    }

    @Override // defpackage.i96
    public final boolean g0() {
        return this.i;
    }

    @Override // defpackage.i96
    public final boolean x() {
        return this.m;
    }
}
