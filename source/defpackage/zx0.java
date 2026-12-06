package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zx0 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ qf2 n;

    public /* synthetic */ zx0(boolean z, qf2 qf2Var, byte b) {
        this.i = b;
        this.m = z;
        this.n = qf2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        qf2 qf2Var = this.n;
        boolean z = this.m;
        switch (b) {
            case 0:
                if (z) {
                    qf2Var.b();
                }
                break;
            default:
                if (!z) {
                    qf2Var.b();
                }
                break;
        }
        return unit;
    }
}
