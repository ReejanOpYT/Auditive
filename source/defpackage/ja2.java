package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ja2 extends le4 implements ia2 {
    public ga2 i;

    @Override // defpackage.le4
    public final void onAttach() {
        super.onAttach();
        this.i.a.b(this);
    }

    @Override // defpackage.le4
    public final void onDetach() {
        this.i.a.k(this);
    }
}
