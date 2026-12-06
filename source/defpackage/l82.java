package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l82 extends dy0 {
    public Object i;
    public /* synthetic */ Object m;
    public final /* synthetic */ wk n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(wk wkVar, cy0 cy0Var) {
        super(cy0Var);
        this.n = wkVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.emit(null, this);
    }
}
