package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hu6 extends dy0 {
    public s72 i;
    public ju6 m;
    public fc3 n;
    public Object o;
    public Object p;
    public /* synthetic */ Object q;
    public final /* synthetic */ iu6 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu6(iu6 iu6Var, cy0 cy0Var) {
        super(cy0Var);
        this.r = iu6Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        this.r.collect(null, this);
        return vz0.i;
    }
}
