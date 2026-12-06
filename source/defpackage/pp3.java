package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pp3 implements ta4, AdapterView.OnItemClickListener {
    public Context i;
    public LayoutInflater m;
    public t94 n;
    public ExpandedMenuView o;
    public sa4 p;
    public op3 q;

    public pp3(ContextWrapper contextWrapper) {
        this.i = contextWrapper;
        this.m = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.ta4
    public final void a(t94 t94Var, boolean z) {
        sa4 sa4Var = this.p;
        if (sa4Var != null) {
            sa4Var.a(t94Var, z);
        }
    }

    @Override // defpackage.ta4
    public final boolean c(nw6 nw6Var) {
        boolean zHasVisibleItems = nw6Var.hasVisibleItems();
        Context context = nw6Var.a;
        if (!zHasVisibleItems) {
            return false;
        }
        v94 v94Var = new v94();
        v94Var.i = nw6Var;
        v9 v9Var = new v9(context);
        r9 r9Var = (r9) v9Var.n;
        pp3 pp3Var = new pp3(r9Var.a);
        v94Var.n = pp3Var;
        pp3Var.p = v94Var;
        nw6Var.b(pp3Var, context);
        pp3 pp3Var2 = v94Var.n;
        op3 op3Var = pp3Var2.q;
        if (op3Var == null) {
            op3Var = new op3(pp3Var2);
            pp3Var2.q = op3Var;
        }
        r9Var.g = op3Var;
        r9Var.h = v94Var;
        View view = nw6Var.o;
        if (view != null) {
            r9Var.e = view;
        } else {
            r9Var.c = nw6Var.n;
            r9Var.d = nw6Var.m;
        }
        r9Var.f = v94Var;
        w9 w9VarF = v9Var.f();
        v94Var.m = w9VarF;
        w9VarF.setOnDismissListener(v94Var);
        WindowManager.LayoutParams attributes = v94Var.m.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        v94Var.m.show();
        sa4 sa4Var = this.p;
        if (sa4Var == null) {
            return true;
        }
        sa4Var.D(nw6Var);
        return true;
    }

    @Override // defpackage.ta4
    public final boolean d() {
        return false;
    }

    @Override // defpackage.ta4
    public final boolean e(y94 y94Var) {
        return false;
    }

    @Override // defpackage.ta4
    public final void f(sa4 sa4Var) {
        throw null;
    }

    @Override // defpackage.ta4
    public final boolean h(y94 y94Var) {
        return false;
    }

    @Override // defpackage.ta4
    public final void i() {
        op3 op3Var = this.q;
        if (op3Var != null) {
            op3Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.ta4
    public final void k(Context context, t94 t94Var) {
        if (this.i != null) {
            this.i = context;
            if (this.m == null) {
                this.m = LayoutInflater.from(context);
            }
        }
        this.n = t94Var;
        op3 op3Var = this.q;
        if (op3Var != null) {
            op3Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.n.q(this.q.getItem(i), this, 0);
    }
}
