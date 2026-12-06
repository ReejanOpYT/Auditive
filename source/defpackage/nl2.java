package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nl2 extends dy0 {
    public /* synthetic */ Object i;
    public final /* synthetic */ ol2 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl2(ol2 ol2Var, dy0 dy0Var) {
        super(dy0Var);
        this.m = ol2Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.e(this);
    }
}
