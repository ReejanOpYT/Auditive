package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sl5 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ xl5 m;

    public /* synthetic */ sl5(xl5 xl5Var, byte b) {
        this.i = b;
        this.m = xl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        xl5 xl5Var = this.m;
        switch (b) {
            case 0:
                xl5Var.R = true;
                break;
            case 1:
                xl5Var.m();
                break;
            default:
                if (!xl5Var.X) {
                    o54 o54Var = xl5Var.C;
                    o54Var.getClass();
                    o54Var.b(xl5Var);
                }
                break;
        }
    }
}
