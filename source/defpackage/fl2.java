package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fl2 extends dy0 {
    public String i;
    public String m;
    public String n;
    public at5 o;
    public at5 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ gl2 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl2(gl2 gl2Var, dy0 dy0Var) {
        super(dy0Var);
        this.r = gl2Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.a(null, null, this);
    }
}
