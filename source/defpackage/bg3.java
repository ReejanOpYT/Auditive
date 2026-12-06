package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bg3 extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ sd0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bg3(sd0 sd0Var, byte b) {
        super(1);
        this.m = b;
        this.n = sd0Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.m;
        Unit unit = Unit.a;
        sd0 sd0Var = this.n;
        switch (b) {
            case 0:
                sd0Var.cancel();
                break;
            case 1:
                sd0Var.cancel();
                break;
            default:
                sd0Var.cancel();
                break;
        }
        return unit;
    }
}
