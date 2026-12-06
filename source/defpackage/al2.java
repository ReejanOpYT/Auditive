package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class al2 extends dy0 {
    public String i;
    public String m;
    public /* synthetic */ Object n;
    public final /* synthetic */ bl2 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al2(bl2 bl2Var, dy0 dy0Var) {
        super(dy0Var);
        this.o = bl2Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.e(null, null, null, this);
    }
}
