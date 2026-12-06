package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pl1 extends dy0 {
    public /* synthetic */ Object i;
    public int m;
    public final /* synthetic */ ol1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl1(ol1 ol1Var, cy0 cy0Var) {
        super(cy0Var);
        this.n = ol1Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.m |= Integer.MIN_VALUE;
        return this.n.collect(null, this);
    }
}
