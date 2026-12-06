package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wu1 extends ig3 implements sf2 {
    public final /* synthetic */ boolean m;
    public final /* synthetic */ qf2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu1(qf2 qf2Var, boolean z) {
        super(1);
        this.m = z;
        this.n = qf2Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        ((wn2) obj).setClip(!this.m && ((Boolean) this.n.b()).booleanValue());
        return Unit.a;
    }
}
