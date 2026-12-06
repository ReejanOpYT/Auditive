package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pp6 extends dy0 {
    public /* synthetic */ Object i;
    public final /* synthetic */ qp6 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp6(qp6 qp6Var, dy0 dy0Var) {
        super(dy0Var);
        this.m = qp6Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.d(null, 0.0f, 0.0f, null, this);
    }
}
