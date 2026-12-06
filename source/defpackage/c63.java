package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c63 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ yp5 m;

    public /* synthetic */ c63(yp5 yp5Var, byte b) {
        this.i = b;
        this.m = yp5Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        yp5 yp5Var = this.m;
        switch (b) {
            case 0:
                yp5Var.cancel();
                break;
            case 1:
                yp5Var.cancel();
                break;
            case 2:
                yp5Var.cancel();
                break;
            case 3:
                yp5Var.cancel();
                break;
            default:
                yp5Var.cancel();
                break;
        }
        return unit;
    }
}
