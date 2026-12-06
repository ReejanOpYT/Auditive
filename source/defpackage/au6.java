package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class au6 extends dy0 {
    public /* synthetic */ Object i;
    public int m;
    public final /* synthetic */ u72 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au6(u72 u72Var, cy0 cy0Var) {
        super(cy0Var);
        this.n = u72Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.m |= Integer.MIN_VALUE;
        this.n.collect(null, this);
        return vz0.i;
    }
}
