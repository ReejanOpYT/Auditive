package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r4 extends rc2 {
    public final /* synthetic */ byte u = 0;
    public final /* synthetic */ View v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.v = actionMenuItemView;
    }

    @Override // defpackage.rc2
    public final il6 b() {
        t4 t4Var;
        byte b = this.u;
        View view = this.v;
        switch (b) {
            case 0:
                s4 s4Var = ((ActionMenuItemView) view).w;
                if (s4Var == null || (t4Var = ((u4) s4Var).a.E) == null) {
                    return null;
                }
                return t4Var.a();
            default:
                t4 t4Var2 = ((w4) view).o.D;
                if (t4Var2 == null) {
                    return null;
                }
                return t4Var2.a();
        }
    }

    @Override // defpackage.rc2
    public final boolean c() {
        il6 il6VarB;
        byte b = this.u;
        View view = this.v;
        switch (b) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                s94 s94Var = actionMenuItemView.u;
                return s94Var != null && s94Var.a(actionMenuItemView.r) && (il6VarB = b()) != null && il6VarB.b();
            default:
                ((w4) view).o.l();
                return true;
        }
    }

    @Override // defpackage.rc2
    public boolean d() {
        switch (this.u) {
            case 1:
                x4 x4Var = ((w4) this.v).o;
                if (x4Var.F != null) {
                    return false;
                }
                x4Var.g();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(w4 w4Var, w4 w4Var2) {
        super(w4Var2);
        this.v = w4Var;
    }
}
