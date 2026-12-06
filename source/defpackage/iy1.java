package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iy1 implements hq3 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ boolean m;

    public /* synthetic */ iy1(byte b, boolean z) {
        this.i = b;
        this.m = z;
    }

    @Override // defpackage.hq3
    public final void invoke(Object obj) {
        byte b = this.i;
        boolean z = this.m;
        y85 y85Var = (y85) obj;
        switch (b) {
            case 0:
                y85Var.t(z);
                break;
            default:
                y85Var.d(z);
                break;
        }
    }
}
