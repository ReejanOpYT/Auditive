package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hb5 extends dy0 {
    public /* synthetic */ Object i;
    public int m;
    public final /* synthetic */ tt n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb5(tt ttVar, cy0 cy0Var) {
        super(cy0Var);
        this.n = ttVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.m |= Integer.MIN_VALUE;
        return this.n.emit(null, this);
    }
}
