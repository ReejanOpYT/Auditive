package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tq4 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ o35 m;

    public /* synthetic */ tq4(o35 o35Var, byte b) {
        this.i = b;
        this.m = o35Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        o35 o35Var = this.m;
        switch (b) {
            case 0:
                o35Var.l((int) (((j83) obj).a >> 32));
                break;
            default:
                o35Var.l(((Integer) obj).intValue());
                break;
        }
        return unit;
    }
}
