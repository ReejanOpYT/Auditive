package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dh3 extends dy0 {
    public String i;
    public String m;
    public Integer n;
    public String o;
    public /* synthetic */ Object p;
    public final /* synthetic */ eh3 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh3(eh3 eh3Var, dy0 dy0Var) {
        super(dy0Var);
        this.q = eh3Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.e(this, null, null, null, null);
    }
}
