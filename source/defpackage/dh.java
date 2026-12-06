package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dh extends dy0 {
    public /* synthetic */ Object i;
    public final /* synthetic */ eh m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh(eh ehVar, dy0 dy0Var) {
        super(dy0Var);
        this.m = ehVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.n |= Integer.MIN_VALUE;
        this.m.a(null, this);
        return vz0.i;
    }
}
