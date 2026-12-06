package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qw4 extends dy0 {
    public le3 i;
    public le3 m;
    public tp5 n;
    public /* synthetic */ Object o;
    public final /* synthetic */ rw4 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw4(rw4 rw4Var, dy0 dy0Var) {
        super(dy0Var);
        this.p = rw4Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.c(null, this);
    }
}
