package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q32 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ n42 m;
    public final /* synthetic */ kw7 n;

    public /* synthetic */ q32(n42 n42Var, kw7 kw7Var, byte b) {
        this.i = b;
        this.m = n42Var;
        this.n = kw7Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        kw7 kw7Var = this.n;
        n42 n42Var = this.m;
        switch (b) {
            case 0:
                n42Var.i(kw7Var, "Top Charts");
                break;
            case 1:
                n42Var.i(kw7Var, "Top Charts");
                break;
            case 2:
                n42Var.i(kw7Var, "Fresh Finds");
                break;
            case 3:
                n42Var.i(kw7Var, "Fresh Finds");
                break;
            default:
                n42Var.i(kw7Var, "Fresh Finds");
                break;
        }
        return unit;
    }
}
