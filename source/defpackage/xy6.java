package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xy6 extends dy0 {
    public rt6 i;
    public /* synthetic */ Object m;
    public final /* synthetic */ zy6 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy6(zy6 zy6Var, s20 s20Var) {
        super(s20Var);
        this.n = zy6Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.g(0L, null, this);
    }
}
