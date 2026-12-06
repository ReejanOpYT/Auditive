package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g10 extends ig3 implements qf2 {
    public final /* synthetic */ i10 m;
    public final /* synthetic */ boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g10(i10 i10Var, boolean z) {
        super(0);
        this.m = i10Var;
        this.n = z;
    }

    @Override // defpackage.qf2
    public final Object b() {
        boolean z = this.n;
        i10 i10Var = this.m;
        i10Var.a = z;
        qf2 qf2Var = i10Var.c;
        if (qf2Var != null) {
            qf2Var.b();
        }
        return Unit.a;
    }
}
