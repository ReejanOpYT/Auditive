package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jg7 extends dy0 {
    public ai5 i;
    public String m;
    public String[] n;
    public int o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ lg7 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg7(lg7 lg7Var, dy0 dy0Var) {
        super(dy0Var);
        this.r = lg7Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.e(null, 0, this);
    }
}
