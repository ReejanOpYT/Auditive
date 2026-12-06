package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v17 extends le4 {
    public boolean i;

    @Override // defpackage.le4
    public final void onAttach() {
        this.i = true;
    }

    @Override // defpackage.le4
    public final void onDetach() {
        this.i = false;
    }

    public final String toString() {
        return "<tail>";
    }
}
