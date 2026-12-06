package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jp4 extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ eq4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp4(eq4 eq4Var, byte b) {
        super(1);
        this.m = b;
        this.n = eq4Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.m;
        eq4 eq4Var = this.n;
        switch (b) {
            case 0:
                qp4 qp4Var = (qp4) obj;
                qp4Var.getClass();
                return Boolean.valueOf(!eq4Var.m.containsKey(Integer.valueOf(qp4Var.q)));
            default:
                qp4 qp4Var2 = (qp4) obj;
                qp4Var2.getClass();
                return Boolean.valueOf(!eq4Var.m.containsKey(Integer.valueOf(qp4Var2.q)));
        }
    }
}
