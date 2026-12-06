package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gi implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ li m;
    public final /* synthetic */ u37 n;

    public /* synthetic */ gi(li liVar, u37 u37Var, byte b) {
        this.i = b;
        this.m = liVar;
        this.n = u37Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        u37 u37Var = this.n;
        li liVar = this.m;
        byte b2 = 2;
        switch (b) {
            case 0:
                fi fiVar = liVar.f;
                ch chVar = new ch(u37Var, b2);
                at5 at5Var = new at5();
                liVar.e.c("dataBuilder", fiVar, new md(at5Var, chVar, b2));
                Object obj = at5Var.i;
                if (obj != null) {
                    return (t37) obj;
                }
                ua3.s0("result");
                throw null;
            case 1:
                fi fiVar2 = liVar.g;
                gi giVar = new gi(liVar, u37Var, b2);
                at5 at5Var2 = new at5();
                liVar.e.c("positioner", fiVar2, new md(at5Var2, giVar, b2));
                Object obj2 = at5Var2.i;
                if (obj2 != null) {
                    return (tr5) obj2;
                }
                ua3.s0("result");
                throw null;
            default:
                Object objB = liVar.c.b();
                sh3 sh3Var = (sh3) (((sh3) objB).g() ? objB : null);
                return sh3Var == null ? tr5.e : u37Var.e(sh3Var).i(sh3Var.Y(0L));
        }
    }
}
