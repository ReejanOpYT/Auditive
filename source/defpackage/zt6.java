package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zt6 extends sc2 {
    public final /* synthetic */ b76 b;
    public final /* synthetic */ pj0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt6(pj0 pj0Var, b76 b76Var, b76 b76Var2) {
        super(b76Var);
        this.c = pj0Var;
        this.b = b76Var2;
    }

    @Override // defpackage.sc2, defpackage.b76
    public final a76 h(long j) {
        a76 a76VarH = this.b.h(j);
        d76 d76Var = a76VarH.a;
        long j2 = d76Var.a;
        long j3 = d76Var.b;
        long j4 = this.c.m;
        d76 d76Var2 = new d76(j2, j3 + j4);
        d76 d76Var3 = a76VarH.b;
        return new a76(d76Var2, new d76(d76Var3.a, d76Var3.b + j4));
    }
}
