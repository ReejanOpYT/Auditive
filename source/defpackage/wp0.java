package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class wp0 implements xd0 {
    public final /* synthetic */ byte i;
    public final yp0 m;

    public /* synthetic */ wp0(yp0 yp0Var, byte b) {
        this.i = b;
        this.m = yp0Var;
    }

    @Override // defpackage.xd0
    public final void a(sd0 sd0Var, Throwable th) {
        byte b = this.i;
        yp0 yp0Var = this.m;
        switch (b) {
            case 0:
                yp0Var.completeExceptionally(th);
                break;
            default:
                yp0Var.completeExceptionally(th);
                break;
        }
    }

    @Override // defpackage.xd0
    public final void e(sd0 sd0Var, sw5 sw5Var) {
        byte b = this.i;
        yp0 yp0Var = this.m;
        switch (b) {
            case 0:
                if (!sw5Var.a.h()) {
                    yp0Var.completeExceptionally(new dq0(sw5Var));
                } else {
                    yp0Var.complete(sw5Var.b);
                }
                break;
            default:
                yp0Var.complete(sw5Var);
                break;
        }
    }
}
