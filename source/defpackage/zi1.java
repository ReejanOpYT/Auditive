package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zi1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ fu6 m;

    public /* synthetic */ zi1(fu6 fu6Var, byte b) {
        this.i = b;
        this.m = fu6Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        fu6 fu6Var = this.m;
        switch (b) {
            case 0:
                return Float.valueOf(((Number) fu6Var.getValue()).floatValue());
            case 1:
                return Float.valueOf(((Number) fu6Var.getValue()).floatValue());
            case 2:
                return Float.valueOf(((Number) fu6Var.getValue()).floatValue());
            case 3:
                return Float.valueOf(((Number) fu6Var.getValue()).floatValue());
            case 4:
                return Float.valueOf(((Number) fu6Var.getValue()).floatValue());
            case 5:
                pv4 pv4Var = (pv4) fu6Var.getValue();
                long j = pv4Var.a;
                return pv4Var;
            case 6:
                ll llVar = a96.a;
                pv4 pv4Var2 = (pv4) fu6Var.getValue();
                long j2 = pv4Var2.a;
                return pv4Var2;
            case 7:
                return Boolean.valueOf(((Number) fu6Var.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) fu6Var.getValue()).floatValue() > 0.0f);
        }
    }
}
