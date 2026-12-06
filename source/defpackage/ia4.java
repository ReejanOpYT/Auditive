package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ia4 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ka4 i;

    public ia4(ka4 ka4Var) {
        this.i = ka4Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.i.c();
    }
}
