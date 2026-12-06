package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tp3 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ wp3 m;

    public /* synthetic */ tp3(wp3 wp3Var, byte b) {
        this.i = b;
        this.m = wp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        wp3 wp3Var = this.m;
        switch (b) {
            case 0:
                lq1 lq1Var = wp3Var.n;
                if (lq1Var != null) {
                    lq1Var.setListSelectionHidden(true);
                    lq1Var.requestLayout();
                }
                break;
            default:
                lq1 lq1Var2 = wp3Var.n;
                if (lq1Var2 != null) {
                    WeakHashMap weakHashMap = vo7.a;
                    if (lq1Var2.isAttachedToWindow() && wp3Var.n.getCount() > wp3Var.n.getChildCount() && wp3Var.n.getChildCount() <= wp3Var.x) {
                        wp3Var.K.setInputMethodMode(2);
                        wp3Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
