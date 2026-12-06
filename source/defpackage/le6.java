package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class le6 extends dy0 {
    public /* synthetic */ Object i;
    public int m;
    public final /* synthetic */ ke6 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le6(ke6 ke6Var, cy0 cy0Var) {
        super(cy0Var);
        this.n = ke6Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.m |= Integer.MIN_VALUE;
        return this.n.collect(null, this);
    }
}
