package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zr3 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sz3 m;

    public /* synthetic */ zr3(sz3 sz3Var, byte b) {
        this.i = b;
        this.m = sz3Var;
    }

    @Override // defpackage.qf2
    public final Object b() throws Exception {
        byte b = this.i;
        Unit unit = Unit.a;
        sz3 sz3Var = this.m;
        switch (b) {
            case 0:
                sz3Var.N(null);
                break;
            default:
                sz3Var.N(new String[]{"application/json", "text/plain", "*/*"});
                break;
        }
        return unit;
    }
}
