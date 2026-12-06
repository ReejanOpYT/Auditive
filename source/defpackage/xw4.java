package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xw4 extends ig3 implements qf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ dx4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xw4(dx4 dx4Var, byte b) {
        super(0);
        this.m = b;
        this.n = dx4Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.m;
        Unit unit = Unit.a;
        dx4 dx4Var = this.n;
        switch (b) {
            case 0:
                dx4Var.c();
                break;
            case 1:
                dx4Var.b();
                break;
            default:
                dx4Var.c();
                break;
        }
        return unit;
    }
}
