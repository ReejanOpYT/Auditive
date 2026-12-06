package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o32 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ n42 m;
    public final /* synthetic */ d12 n;

    public /* synthetic */ o32(n42 n42Var, d12 d12Var, byte b) {
        this.i = b;
        this.m = n42Var;
        this.n = d12Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        d12 d12Var = this.n;
        n42 n42Var = this.m;
        switch (b) {
            case 0:
                n42Var.i(d12Var.b, d12Var.a);
                break;
            default:
                n42Var.i(d12Var.b, d12Var.a);
                break;
        }
        return unit;
    }
}
