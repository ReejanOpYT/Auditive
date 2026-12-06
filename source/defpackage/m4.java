package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m4 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ActionBarOverlayLayout m;

    public /* synthetic */ m4(ActionBarOverlayLayout actionBarOverlayLayout, byte b) {
        this.i = b;
        this.m = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        ActionBarOverlayLayout actionBarOverlayLayout = this.m;
        switch (b) {
            case 0:
                actionBarOverlayLayout.d();
                actionBarOverlayLayout.H = actionBarOverlayLayout.o.animate().translationY(0.0f).setListener(actionBarOverlayLayout.I);
                break;
            default:
                actionBarOverlayLayout.d();
                actionBarOverlayLayout.H = actionBarOverlayLayout.o.animate().translationY(-actionBarOverlayLayout.o.getHeight()).setListener(actionBarOverlayLayout.I);
                break;
        }
    }
}
