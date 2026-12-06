package defpackage;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class km implements OnBackInvokedCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf2 b;

    public /* synthetic */ km(qf2 qf2Var, byte b) {
        this.a = b;
        this.b = qf2Var;
    }

    public final void onBackInvoked() {
        byte b = this.a;
        qf2 qf2Var = this.b;
        switch (b) {
            case 0:
                if (qf2Var != null) {
                    qf2Var.b();
                }
                break;
            default:
                qf2Var.b();
                break;
        }
    }
}
