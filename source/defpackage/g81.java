package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g81 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ss5 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ l81 e;

    public g81(l81 l81Var, ss5 ss5Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = l81Var;
        this.b = ss5Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ss5 ss5Var = this.b;
        l81 l81Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                l81Var.c(ss5Var);
                l81Var.q.remove(ss5Var);
                l81Var.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                l81Var.c(ss5Var);
                l81Var.o.remove(ss5Var);
                l81Var.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.getClass();
                break;
            default:
                this.e.getClass();
                break;
        }
    }

    public g81(l81 l81Var, ss5 ss5Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = l81Var;
        this.b = ss5Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
