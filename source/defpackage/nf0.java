package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nf0 extends dy0 {
    public String i;
    public lf0 m;
    public an4 n;
    public boolean o;
    public /* synthetic */ Object p;
    public final /* synthetic */ pf0 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf0(pf0 pf0Var, dy0 dy0Var) {
        super(dy0Var);
        this.q = pf0Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.d(null, false, null, this);
    }
}
