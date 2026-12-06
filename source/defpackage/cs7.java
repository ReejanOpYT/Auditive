package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cs7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ js7 a;
    public final /* synthetic */ xs7 b;
    public final /* synthetic */ xs7 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public cs7(js7 js7Var, xs7 xs7Var, xs7 xs7Var2, int i, View view) {
        this.a = js7Var;
        this.b = xs7Var;
        this.c = xs7Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        js7 js7Var = this.a;
        is7 is7Var = js7Var.a;
        is7Var.e(animatedFraction);
        float fC = is7Var.c();
        PathInterpolator pathInterpolator = fs7.e;
        int i = Build.VERSION.SDK_INT;
        xs7 xs7Var = this.b;
        ns7 ms7Var = i >= 34 ? new ms7(xs7Var) : i >= 30 ? new ls7(xs7Var) : new ks7(xs7Var);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            us7 us7Var = xs7Var.a;
            if (i3 == 0) {
                ms7Var.c(i2, us7Var.g(i2));
            } else {
                c73 c73VarG = us7Var.g(i2);
                c73 c73VarG2 = this.c.a.g(i2);
                float f = 1.0f - fC;
                ms7Var.c(i2, xs7.a(c73VarG, (int) (((double) ((c73VarG.a - c73VarG2.a) * f)) + 0.5d), (int) (((double) ((c73VarG.b - c73VarG2.b) * f)) + 0.5d), (int) (((double) ((c73VarG.c - c73VarG2.c) * f)) + 0.5d), (int) (((double) ((c73VarG.d - c73VarG2.d) * f)) + 0.5d)));
            }
        }
        fs7.h(this.e, ms7Var.b(), Collections.singletonList(js7Var));
    }
}
