package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class te5 extends dy0 {
    public /* synthetic */ Object i;
    public final /* synthetic */ ue5 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te5(ue5 ue5Var, dy0 dy0Var) {
        super(dy0Var);
        this.m = ue5Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.n |= Integer.MIN_VALUE;
        Object objF = this.m.f(null, this);
        return objF == vz0.i ? objF : new ex5(objF);
    }
}
