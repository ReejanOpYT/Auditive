package defpackage;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class up3 implements AbsListView.OnScrollListener {
    public final /* synthetic */ wp3 a;

    public up3(wp3 wp3Var) {
        this.a = wp3Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        wp3 wp3Var = this.a;
        tp3 tp3Var = wp3Var.C;
        eo eoVar = wp3Var.K;
        if (i != 1 || eoVar.getInputMethodMode() == 2 || eoVar.getContentView() == null) {
            return;
        }
        wp3Var.G.removeCallbacks(tp3Var);
        tp3Var.run();
    }
}
