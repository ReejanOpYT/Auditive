package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xs7 {
    public static final xs7 b;
    public final us7 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = ts7.s;
        } else if (i >= 30) {
            b = ss7.r;
        } else {
            b = us7.b;
        }
    }

    public xs7(xs7 xs7Var) {
        if (xs7Var == null) {
            this.a = new us7(this);
            return;
        }
        us7 us7Var = xs7Var.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && (us7Var instanceof ts7)) {
            this.a = new ts7(this, (ts7) us7Var);
        } else if (i >= 30 && (us7Var instanceof ss7)) {
            this.a = new ss7(this, (ss7) us7Var);
        } else if (us7Var instanceof rs7) {
            this.a = new rs7(this, (rs7) us7Var);
        } else if (us7Var instanceof qs7) {
            this.a = new qs7(this, (qs7) us7Var);
        } else if (us7Var instanceof ps7) {
            this.a = new ps7(this, (ps7) us7Var);
        } else if (us7Var instanceof os7) {
            this.a = new os7(this, (os7) us7Var);
        } else {
            this.a = new us7(this);
        }
        us7Var.e(this);
    }

    public static c73 a(c73 c73Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, c73Var.a - i);
        int iMax2 = Math.max(0, c73Var.b - i2);
        int iMax3 = Math.max(0, c73Var.c - i3);
        int iMax4 = Math.max(0, c73Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? c73Var : c73.b(iMax, iMax2, iMax3, iMax4);
    }

    public static xs7 c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        xs7 xs7Var = new xs7(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = vo7.a;
            xs7 xs7VarA = po7.a(view);
            us7 us7Var = xs7Var.a;
            us7Var.t(xs7VarA);
            us7Var.d(view.getRootView());
            us7Var.u(view.getWindowSystemUiVisibility());
        }
        return xs7Var;
    }

    public final WindowInsets b() {
        us7 us7Var = this.a;
        if (us7Var instanceof os7) {
            return ((os7) us7Var).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xs7) {
            return Objects.equals(this.a, ((xs7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        us7 us7Var = this.a;
        if (us7Var == null) {
            return 0;
        }
        return us7Var.hashCode();
    }

    public xs7(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new ts7(this, windowInsets);
        } else if (i >= 30) {
            this.a = new ss7(this, windowInsets);
        } else {
            this.a = new rs7(this, windowInsets);
        }
    }
}
