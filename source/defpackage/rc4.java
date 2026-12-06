package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rc4 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ fl6 m;
    public final /* synthetic */ qf2 n;

    public /* synthetic */ rc4(fl6 fl6Var, qf2 qf2Var, byte b) {
        this.i = b;
        this.m = fl6Var;
        this.n = qf2Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        qf2 qf2Var = this.n;
        fl6 fl6Var = this.m;
        switch (b) {
            case 0:
                if (!fl6Var.d()) {
                    qf2Var.b();
                }
                break;
            default:
                if (!fl6Var.d()) {
                    qf2Var.b();
                }
                break;
        }
        return unit;
    }
}
