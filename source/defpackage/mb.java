package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mb extends dy0 {
    public xs5 i;
    public /* synthetic */ Object m;
    public final /* synthetic */ pb n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb(pb pbVar, dy0 dy0Var) {
        super(dy0Var);
        this.n = pbVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.E0(0.0f, this);
    }
}
