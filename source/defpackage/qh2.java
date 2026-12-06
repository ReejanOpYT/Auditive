package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qh2 extends dy0 {
    public String i;
    public String m;
    public nk2 n;
    public an4 o;
    public dj2 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ dj2 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh2(dj2 dj2Var, dy0 dy0Var) {
        super(dy0Var);
        this.r = dj2Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.e(null, null, this);
    }
}
