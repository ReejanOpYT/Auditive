package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vp1 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ xp1 m;
    public final /* synthetic */ yp1 n;

    public /* synthetic */ vp1(xp1 xp1Var, yp1 yp1Var, byte b) {
        this.i = b;
        this.m = xp1Var;
        this.n = yp1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        yp1 yp1Var = this.n;
        xp1 xp1Var = this.m;
        switch (b) {
            case 0:
                yp1Var.H(xp1Var.a, xp1Var.b);
                break;
            case 1:
                yp1Var.C(xp1Var.a, xp1Var.b);
                break;
            case 2:
                yp1Var.w(xp1Var.a, xp1Var.b);
                break;
            default:
                yp1Var.D(xp1Var.a, xp1Var.b);
                break;
        }
    }
}
