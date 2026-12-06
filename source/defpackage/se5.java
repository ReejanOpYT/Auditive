package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class se5 extends dy0 {
    public an4 i;
    public ue5 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ue5 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se5(ue5 ue5Var, dy0 dy0Var) {
        super(dy0Var);
        this.o = ue5Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        Object objE = this.o.e(this);
        return objE == vz0.i ? objE : new ex5(objE);
    }
}
