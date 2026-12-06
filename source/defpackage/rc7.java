package defpackage;

import android.app.NotificationManager;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rc7 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ld7 m;

    public /* synthetic */ rc7(ld7 ld7Var, byte b) {
        this.i = b;
        this.m = ld7Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        Object dx5Var;
        byte b = this.i;
        ld7 ld7Var = this.m;
        switch (b) {
            case 0:
                try {
                    Object systemService = ld7Var.a.getSystemService("notification");
                    dx5Var = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    break;
                } catch (Throwable th) {
                    dx5Var = new dx5(th);
                }
                return (NotificationManager) (dx5Var instanceof dx5 ? null : dx5Var);
            default:
                return Boolean.valueOf(ld7Var.u());
        }
    }
}
