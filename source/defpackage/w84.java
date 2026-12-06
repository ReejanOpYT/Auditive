package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w84 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ie2 m;
    public final /* synthetic */ y84 n;
    public final /* synthetic */ sq3 o;
    public final /* synthetic */ h54 p;

    public /* synthetic */ w84(ie2 ie2Var, y84 y84Var, sq3 sq3Var, h54 h54Var, byte b) {
        this.i = b;
        this.m = ie2Var;
        this.n = y84Var;
        this.o = sq3Var;
        this.p = h54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        h54 h54Var = this.p;
        sq3 sq3Var = this.o;
        y84 y84Var = this.n;
        ie2 ie2Var = this.m;
        switch (b) {
            case 0:
                y84Var.m(ie2Var.m, (u84) ie2Var.n, sq3Var, h54Var);
                break;
            case 1:
                y84Var.s(ie2Var.m, (u84) ie2Var.n, sq3Var, h54Var);
                break;
            default:
                y84Var.q(ie2Var.m, (u84) ie2Var.n, sq3Var, h54Var);
                break;
        }
    }
}
