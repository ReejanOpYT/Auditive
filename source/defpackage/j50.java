package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j50 extends dy0 {
    public Object i;
    public y96 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ k50 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j50(k50 k50Var, dy0 dy0Var) {
        super(dy0Var);
        this.o = k50Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.a(this);
    }
}
