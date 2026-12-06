package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends dy0 {
    public i06 i;
    public /* synthetic */ Object m;
    public final /* synthetic */ u72 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(u72 u72Var, cy0 cy0Var) {
        super(cy0Var);
        this.n = u72Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.collect(null, this);
    }
}
