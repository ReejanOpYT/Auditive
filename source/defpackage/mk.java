package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mk extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ ok n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mk(ok okVar, byte b) {
        super(1);
        this.m = b;
        this.n = okVar;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.m;
        Unit unit = Unit.a;
        ok okVar = this.n;
        switch (b) {
            case 0:
                a75 a75Var = okVar.q;
                a75Var.getClass();
                long j = okVar.s;
                z65.h((z65) obj, a75Var, okVar.o.b.a((((long) a75Var.i) << 32) | (4294967295L & ((long) a75Var.m)), j, th3.i));
                break;
            default:
                a75 a75Var2 = okVar.p;
                a75Var2.getClass();
                long j2 = okVar.r;
                z65.h((z65) obj, a75Var2, okVar.o.b.a((((long) a75Var2.i) << 32) | (4294967295L & ((long) a75Var2.m)), j2, th3.i));
                break;
        }
        return unit;
    }
}
