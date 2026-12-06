package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.auditive.app.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ka4 {
    public final Context a;
    public final t94 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public sa4 h;
    public ha4 i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final ia4 k = new ia4(this);

    public ka4(Context context, t94 t94Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = t94Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final ha4 a() {
        ha4 ut6Var = this.i;
        if (ut6Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            ja4.a(defaultDisplay, point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                ut6Var = new dg0(context2, this.e, this.d, this.c);
            } else {
                ut6Var = new ut6(context2, this.b, this.e, this.d, this.c);
            }
            ut6Var.l(this.b);
            ut6Var.r(this.k);
            ut6Var.n(this.e);
            ut6Var.f(this.h);
            ut6Var.o(this.g);
            ut6Var.p(this.f);
            this.i = ut6Var;
        }
        return ut6Var;
    }

    public final boolean b() {
        ha4 ha4Var = this.i;
        return ha4Var != null && ha4Var.b();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        ha4 ha4VarA = a();
        ha4VarA.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = vo7.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            ha4VarA.q(i);
            ha4VarA.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            ha4VarA.i = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        ha4VarA.g();
    }
}
