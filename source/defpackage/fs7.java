package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.auditive.app.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fs7 extends is7 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final t02 f = new t02();
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void f(js7 js7Var, View view) {
        hn0 hn0VarJ = j(view);
        if (hn0VarJ != null) {
            hn0VarJ.d(js7Var);
            if (hn0VarJ.i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(js7Var, viewGroup.getChildAt(i));
            }
        }
    }

    public static void g(View view, js7 js7Var, xs7 xs7Var, boolean z) {
        hn0 hn0VarJ = j(view);
        if (hn0VarJ != null) {
            hn0VarJ.m = xs7Var;
            if (!z) {
                hn0VarJ.e();
                z = hn0VarJ.i == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), js7Var, xs7Var, z);
            }
        }
    }

    public static void h(View view, xs7 xs7Var, List list) {
        hn0 hn0VarJ = j(view);
        if (hn0VarJ != null) {
            xs7Var = hn0VarJ.f(xs7Var, list);
            if (hn0VarJ.i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), xs7Var, list);
            }
        }
    }

    public static void i(View view, js7 js7Var, bp7 bp7Var) {
        hn0 hn0VarJ = j(view);
        if (hn0VarJ != null) {
            hn0VarJ.g(js7Var, bp7Var);
            if (hn0VarJ.i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), js7Var, bp7Var);
            }
        }
    }

    public static hn0 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof es7) {
            return ((es7) tag).a;
        }
        return null;
    }
}
