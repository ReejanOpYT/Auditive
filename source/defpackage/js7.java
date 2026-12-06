package defpackage;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.auditive.app.R;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class js7 {
    public is7 a;

    public js7(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new hs7(d84.b(i, interpolator, j));
        } else {
            this.a = new fs7(i, interpolator, j);
        }
    }

    public static void a(View view, hn0 hn0Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            hs7.h(view, hn0Var);
            return;
        }
        PathInterpolator pathInterpolator = fs7.e;
        View.OnApplyWindowInsetsListener es7Var = hn0Var != null ? new es7(view, hn0Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, es7Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(es7Var);
        }
    }
}
