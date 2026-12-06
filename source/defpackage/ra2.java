package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ra2 extends le4 implements fa2 {
    @Override // defpackage.fa2
    public final void q(da2 da2Var) {
        View viewX = jb1.x(this);
        da2Var.c(getNode().isAttached() && jb1.x(this).hasFocusable());
        View viewFindFocus = viewX.findFocus();
        if (viewFindFocus != null) {
            da2Var.d(w92.a(viewFindFocus, viewX));
        }
    }
}
