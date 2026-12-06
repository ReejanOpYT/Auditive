package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ht4 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ kt4 m;

    public /* synthetic */ ht4(kt4 kt4Var, byte b) {
        this.i = b;
        this.m = kt4Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        kt4 kt4Var = this.m;
        switch (b) {
            case 0:
                re0 re0Var = kt4Var.a0;
                re0Var.getClass();
                kt4Var.J0(re0Var, kt4Var.Z);
                break;
            default:
                kt4 kt4Var2 = kt4Var.H;
                if (kt4Var2 != null) {
                    kt4Var2.X0();
                }
                break;
        }
        return unit;
    }
}
