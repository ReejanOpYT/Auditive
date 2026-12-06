package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hd2 extends vw4 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd2(ef efVar) {
        super(true);
        this.d = (byte) 2;
        this.e = efVar;
    }

    @Override // defpackage.vw4
    public final void b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                od2 od2Var = (od2) obj;
                od2Var.y(true);
                if (!od2Var.h.a) {
                    od2Var.g.c();
                } else {
                    od2Var.M();
                }
                break;
            case 1:
                ((eq4) obj).l();
                break;
            default:
                ((ef) obj).invoke(this);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd2(Object obj, byte b) {
        super(false);
        this.d = b;
        this.e = obj;
    }
}
