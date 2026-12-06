package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d92 extends dy0 {
    public /* synthetic */ Object i;
    public int m;
    public s72 n;
    public final /* synthetic */ wk o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d92(wk wkVar, cy0 cy0Var) {
        super(cy0Var);
        this.o = wkVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.m |= Integer.MIN_VALUE;
        return this.o.emit(null, this);
    }
}
