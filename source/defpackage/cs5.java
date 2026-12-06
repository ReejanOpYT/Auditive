package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs5 {
    public xr5 a;
    public ArrayList b;
    public byte c;
    public byte d;
    public short e;
    public short f;

    public static void b(ss5 ss5Var) {
        RecyclerView recyclerView;
        int i = ss5Var.i;
        if (ss5Var.e() || (i & 4) != 0 || (recyclerView = ss5Var.q) == null) {
            return;
        }
        recyclerView.C(ss5Var);
    }

    public abstract boolean a(ss5 ss5Var, ss5 ss5Var2, n02 n02Var, n02 n02Var2);

    public final void c(ss5 ss5Var) {
        xr5 xr5Var = this.a;
        if (xr5Var != null) {
            RecyclerView recyclerView = xr5Var.a;
            boolean z = true;
            ss5Var.m(true);
            View view = ss5Var.a;
            if (ss5Var.g != null && ss5Var.h == null) {
                ss5Var.g = null;
            }
            ss5Var.h = null;
            if ((ss5Var.i & 16) != 0) {
                return;
            }
            ls5 ls5Var = recyclerView.m;
            recyclerView.V();
            q84 q84Var = recyclerView.p;
            pj0 pj0Var = (pj0) q84Var.n;
            xr5 xr5Var2 = (xr5) q84Var.m;
            int iIndexOfChild = xr5Var2.a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                q84Var.Q(view);
            } else if (pj0Var.E(iIndexOfChild)) {
                pj0Var.K(iIndexOfChild);
                q84Var.Q(view);
                xr5Var2.h(iIndexOfChild);
            } else {
                z = false;
            }
            if (z) {
                ss5 ss5VarE = RecyclerView.E(view);
                ls5Var.j(ss5VarE);
                ls5Var.g(ss5VarE);
            }
            recyclerView.W(!z);
            if (z || !ss5Var.i()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public abstract void d(ss5 ss5Var);

    public abstract void e();

    public abstract boolean f();
}
