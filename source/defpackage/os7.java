package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class os7 extends us7 {
    public static boolean i;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public c73[] d;
    public c73 e;
    public xs7 f;
    public c73 g;
    public int h;

    public os7(xs7 xs7Var, os7 os7Var) {
        this(xs7Var, new WindowInsets(os7Var.c));
    }

    private static void A() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            k = cls;
            l = cls.getDeclaredField("mVisibleInsets");
            m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            l.setAccessible(true);
            m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        i = true;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private c73 v(int i2, boolean z) {
        c73 c73VarA = c73.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                c73VarA = c73.a(c73VarA, w(i3, z));
            }
        }
        return c73VarA;
    }

    private c73 x() {
        xs7 xs7Var = this.f;
        return xs7Var != null ? xs7Var.a.j() : c73.e;
    }

    private c73 y(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            ed0.h("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!i) {
            A();
        }
        Method method = j;
        if (method != null && k != null && l != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) l.get(m.get(objInvoke));
                if (rect != null) {
                    return c73.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @Override // defpackage.us7
    public void d(View view) {
        c73 c73VarY = y(view);
        if (c73VarY == null) {
            c73VarY = c73.e;
        }
        s(c73VarY);
    }

    @Override // defpackage.us7
    public void e(xs7 xs7Var) {
        xs7Var.a.t(this.f);
        c73 c73Var = this.g;
        us7 us7Var = xs7Var.a;
        us7Var.s(c73Var);
        us7Var.u(this.h);
    }

    @Override // defpackage.us7
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        os7 os7Var = (os7) obj;
        return Objects.equals(this.g, os7Var.g) && B(this.h, os7Var.h);
    }

    @Override // defpackage.us7
    public c73 g(int i2) {
        return v(i2, false);
    }

    @Override // defpackage.us7
    public c73 h(int i2) {
        return v(i2, true);
    }

    @Override // defpackage.us7
    public final c73 l() {
        c73 c73Var = this.e;
        if (c73Var != null) {
            return c73Var;
        }
        WindowInsets windowInsets = this.c;
        c73 c73VarB = c73.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = c73VarB;
        return c73VarB;
    }

    @Override // defpackage.us7
    public xs7 n(int i2, int i3, int i4, int i5) {
        ns7 ls7Var;
        xs7 xs7VarC = xs7.c(this.c, null);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            ls7Var = new ms7(xs7VarC);
        } else {
            ls7Var = i6 >= 30 ? new ls7(xs7VarC) : new ks7(xs7VarC);
        }
        ls7Var.g(xs7.a(l(), i2, i3, i4, i5));
        ls7Var.e(xs7.a(j(), i2, i3, i4, i5));
        return ls7Var.b();
    }

    @Override // defpackage.us7
    public boolean p() {
        return this.c.isRound();
    }

    @Override // defpackage.us7
    public boolean q(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !z(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.us7
    public void r(c73[] c73VarArr) {
        this.d = c73VarArr;
    }

    @Override // defpackage.us7
    public void s(c73 c73Var) {
        this.g = c73Var;
    }

    @Override // defpackage.us7
    public void t(xs7 xs7Var) {
        this.f = xs7Var;
    }

    @Override // defpackage.us7
    public void u(int i2) {
        this.h = i2;
    }

    public c73 w(int i2, boolean z) {
        c73 c73VarJ;
        int i3;
        c73 c73Var = c73.e;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    c73[] c73VarArr = this.d;
                    c73VarJ = c73VarArr != null ? c73VarArr[jl6.f(8)] : null;
                    if (c73VarJ != null) {
                        return c73VarJ;
                    }
                    c73 c73VarL = l();
                    c73 c73VarX = x();
                    int i4 = c73VarL.d;
                    if (i4 > c73VarX.d) {
                        return c73.b(0, 0, 0, i4);
                    }
                    c73 c73Var2 = this.g;
                    if (c73Var2 != null && !c73Var2.equals(c73Var) && (i3 = this.g.d) > c73VarX.d) {
                        return c73.b(0, 0, 0, i3);
                    }
                } else {
                    if (i2 == 16) {
                        return k();
                    }
                    if (i2 == 32) {
                        return i();
                    }
                    if (i2 == 64) {
                        return m();
                    }
                    if (i2 == 128) {
                        xs7 xs7Var = this.f;
                        xg1 xg1VarF = xs7Var != null ? xs7Var.a.f() : f();
                        if (xg1VarF != null) {
                            DisplayCutout displayCutout = xg1VarF.a;
                            return c73.b(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                        }
                    }
                }
            } else {
                if (z) {
                    c73 c73VarX2 = x();
                    c73 c73VarJ2 = j();
                    return c73.b(Math.max(c73VarX2.a, c73VarJ2.a), 0, Math.max(c73VarX2.c, c73VarJ2.c), Math.max(c73VarX2.d, c73VarJ2.d));
                }
                if ((this.h & 2) == 0) {
                    c73 c73VarL2 = l();
                    xs7 xs7Var2 = this.f;
                    c73VarJ = xs7Var2 != null ? xs7Var2.a.j() : null;
                    int iMin = c73VarL2.d;
                    if (c73VarJ != null) {
                        iMin = Math.min(iMin, c73VarJ.d);
                    }
                    return c73.b(c73VarL2.a, 0, c73VarL2.c, iMin);
                }
            }
        } else {
            if (z) {
                return c73.b(0, Math.max(x().b, l().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return c73.b(0, l().b, 0, 0);
            }
        }
        return c73Var;
    }

    public boolean z(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !w(i2, false).equals(c73.e);
    }

    public os7(xs7 xs7Var, WindowInsets windowInsets) {
        super(xs7Var);
        this.e = null;
        this.c = windowInsets;
    }
}
