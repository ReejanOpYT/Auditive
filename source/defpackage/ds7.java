package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ds7 extends AnimatorListenerAdapter {
    public final /* synthetic */ js7 a;
    public final /* synthetic */ View b;

    public ds7(js7 js7Var, View view) {
        this.a = js7Var;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        js7 js7Var = this.a;
        js7Var.a.e(1.0f);
        fs7.f(js7Var, this.b);
    }
}
