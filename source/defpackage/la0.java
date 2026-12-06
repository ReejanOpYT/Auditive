package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class la0 extends dy0 {
    public int i;
    public int m;
    public oa0 n;
    public /* synthetic */ Object o;
    public final /* synthetic */ oa0 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la0(oa0 oa0Var, dy0 dy0Var) {
        super(dy0Var);
        this.p = oa0Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.c(0, this);
    }
}
