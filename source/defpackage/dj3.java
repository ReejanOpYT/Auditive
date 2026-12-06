package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dj3 extends le4 implements t35 {
    public float i;
    public boolean m;

    @Override // defpackage.t35
    public final Object n(jc1 jc1Var, Object obj) {
        lz5 lz5Var = obj instanceof lz5 ? (lz5) obj : null;
        if (lz5Var == null) {
            lz5Var = new lz5();
        }
        lz5Var.a = this.i;
        lz5Var.b = this.m;
        return lz5Var;
    }
}
