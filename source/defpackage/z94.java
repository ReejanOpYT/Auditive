package defpackage;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z94 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public p44 b;

    public z94(ca4 ca4Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        p44 p44Var = this.b;
        if (p44Var != null) {
            t94 t94Var = ((y94) p44Var.m).n;
            t94Var.h = true;
            t94Var.p(true);
        }
    }
}
