package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cu5 extends dy0 {
    public long i;
    public int m;
    public an4 n;
    public /* synthetic */ Object o;
    public final /* synthetic */ fu5 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu5(fu5 fu5Var, dy0 dy0Var) {
        super(dy0Var);
        this.p = fu5Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.b(0L, 0, this);
    }
}
