package defpackage;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ta7 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Toolbar m;

    public /* synthetic */ ta7(Toolbar toolbar, byte b) {
        this.i = b;
        this.m = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        Toolbar toolbar = this.m;
        switch (b) {
            case 0:
                wa7 wa7Var = toolbar.W;
                y94 y94Var = wa7Var == null ? null : wa7Var.m;
                if (y94Var != null) {
                    y94Var.collapseActionView();
                }
                break;
            default:
                toolbar.m();
                break;
        }
    }
}
