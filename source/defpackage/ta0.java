package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ta0 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ oa0 m;

    public /* synthetic */ ta0(oa0 oa0Var, byte b) {
        this.i = b;
        this.m = oa0Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        oa0 oa0Var = this.m;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                if (th != null) {
                    oa0Var.a(th);
                }
                break;
            case 1:
                if (th != null && !oa0Var.h()) {
                    oa0Var.a(th);
                }
                break;
            default:
                if (th != null && !oa0Var.m()) {
                    oa0Var.a(th);
                }
                break;
        }
        return unit;
    }
}
