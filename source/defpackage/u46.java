package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u46 extends dy0 {
    public long i;
    public /* synthetic */ Object m;
    public final /* synthetic */ v46 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u46(v46 v46Var, dy0 dy0Var) {
        super(dy0Var);
        this.n = v46Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.d0(0L, 0L, this);
    }
}
