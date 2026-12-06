package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yk3 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ al3 m;

    public /* synthetic */ yk3(al3 al3Var, byte b) {
        this.i = b;
        this.m = al3Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        al3 al3Var = this.m;
        switch (b) {
            case 0:
                return Float.valueOf(al3Var.m.b());
            case 1:
                return Float.valueOf(al3Var.m.d());
            default:
                return Float.valueOf(al3Var.m.a() - al3Var.m.c());
        }
    }
}
