package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f74 implements View.OnClickListener {
    public final /* synthetic */ byte i;
    public final /* synthetic */ p74 m;

    public /* synthetic */ f74(p74 p74Var, byte b) {
        this.i = b;
        this.m = p74Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.i;
        p74 p74Var = this.m;
        switch (b) {
            case 0:
                p74Var.dismiss();
                break;
            default:
                if (p74Var.t.g()) {
                    p74Var.q.getClass();
                    e84.j(2);
                }
                p74Var.dismiss();
                break;
        }
    }
}
