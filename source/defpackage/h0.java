package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 implements jz0 {
    public final kz0 i;

    public h0(kz0 kz0Var) {
        kz0Var.getClass();
        this.i = kz0Var;
    }

    @Override // defpackage.lz0
    public final Object C(Object obj, gg2 gg2Var) {
        return gg2Var.invoke(obj, this);
    }

    @Override // defpackage.lz0
    public /* bridge */ lz0 E(kz0 kz0Var) {
        return kh7.D(this, kz0Var);
    }

    @Override // defpackage.lz0
    public final /* bridge */ lz0 R(lz0 lz0Var) {
        return kh7.G(this, lz0Var);
    }

    @Override // defpackage.lz0
    public /* bridge */ jz0 T(kz0 kz0Var) {
        return kh7.t(this, kz0Var);
    }

    @Override // defpackage.jz0
    public final kz0 getKey() {
        return this.i;
    }
}
