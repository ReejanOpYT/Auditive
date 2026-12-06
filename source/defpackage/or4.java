package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class or4 extends dy0 {
    public long i;
    public long m;
    public /* synthetic */ Object n;
    public final /* synthetic */ qr4 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or4(qr4 qr4Var, dy0 dy0Var) {
        super(dy0Var);
        this.o = qr4Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.d0(0L, 0L, this);
    }
}
