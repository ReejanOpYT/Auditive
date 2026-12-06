package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wa7 implements ta4 {
    public t94 i;
    public y94 m;
    public final /* synthetic */ Toolbar n;

    public wa7(Toolbar toolbar) {
        this.n = toolbar;
    }

    @Override // defpackage.ta4
    public final void a(t94 t94Var, boolean z) {
    }

    @Override // defpackage.ta4
    public final boolean c(nw6 nw6Var) {
        return false;
    }

    @Override // defpackage.ta4
    public final boolean d() {
        return false;
    }

    @Override // defpackage.ta4
    public final boolean e(y94 y94Var) {
        Toolbar toolbar = this.n;
        KeyEvent.Callback callback = toolbar.t;
        if (callback instanceof mn0) {
            ((mn0) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.t);
        toolbar.removeView(toolbar.s);
        toolbar.t = null;
        ArrayList arrayList = toolbar.P;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.m = null;
        toolbar.requestLayout();
        y94Var.C = false;
        y94Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // defpackage.ta4
    public final boolean h(y94 y94Var) {
        Toolbar toolbar = this.n;
        toolbar.c();
        ViewParent parent = toolbar.s.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.s);
            }
            toolbar.addView(toolbar.s);
        }
        View actionView = y94Var.getActionView();
        toolbar.t = actionView;
        this.m = y94Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.t);
            }
            xa7 xa7VarH = Toolbar.h();
            xa7VarH.a = (toolbar.y & Token.ASSIGN_MOD) | 8388611;
            xa7VarH.b = (byte) 2;
            toolbar.t.setLayoutParams(xa7VarH);
            toolbar.addView(toolbar.t);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((xa7) childAt.getLayoutParams()).b != 2 && childAt != toolbar.i) {
                toolbar.removeViewAt(childCount);
                toolbar.P.add(childAt);
            }
        }
        toolbar.requestLayout();
        y94Var.C = true;
        y94Var.n.p(false);
        KeyEvent.Callback callback = toolbar.t;
        if (callback instanceof mn0) {
            ((mn0) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // defpackage.ta4
    public final void i() {
        if (this.m != null) {
            t94 t94Var = this.i;
            if (t94Var != null) {
                int size = t94Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.i.getItem(i) == this.m) {
                        return;
                    }
                }
            }
            e(this.m);
        }
    }

    @Override // defpackage.ta4
    public final void k(Context context, t94 t94Var) {
        y94 y94Var;
        t94 t94Var2 = this.i;
        if (t94Var2 != null && (y94Var = this.m) != null) {
            t94Var2.d(y94Var);
        }
        this.i = t94Var;
    }
}
