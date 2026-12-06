package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w02 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ x02 b;

    public w02(x02 x02Var) {
        this.b = x02Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            this.a = false;
            return;
        }
        x02 x02Var = this.b;
        if (((Float) x02Var.z.getAnimatedValue()).floatValue() == 0.0f) {
            x02Var.A = (byte) 0;
            x02Var.d(0);
        } else {
            x02Var.A = (byte) 2;
            x02Var.s.invalidate();
        }
    }
}
