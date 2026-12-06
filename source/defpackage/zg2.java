package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zg2 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ dh2 m;

    public /* synthetic */ zg2(dh2 dh2Var, jg4 jg4Var) {
        this.i = (byte) 0;
        this.m = dh2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        dh2 dh2Var = this.m;
        switch (b) {
            case 0:
                dh2Var.G(null, null);
                return Unit.a;
            case 1:
                return dh2Var.m();
            default:
                return dh2Var.m();
        }
    }

    public /* synthetic */ zg2(dh2 dh2Var, byte b) {
        this.i = b;
        this.m = dh2Var;
    }
}
