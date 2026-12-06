package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g82 extends dy0 {
    public /* synthetic */ Object i;
    public int m;
    public final /* synthetic */ d82 n;
    public s72 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g82(d82 d82Var, cy0 cy0Var) {
        super(cy0Var);
        this.n = d82Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.m |= Integer.MIN_VALUE;
        return this.n.collect(null, this);
    }
}
