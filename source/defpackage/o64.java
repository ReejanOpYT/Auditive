package defpackage;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o64 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ Map i;
    public final /* synthetic */ Map m;
    public final /* synthetic */ u64 n;

    public o64(u64 u64Var, HashMap map, HashMap map2) {
        this.n = u64Var;
        this.i = map;
        this.m = map2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Map map;
        Map map2;
        k05 k05Var;
        u64 u64Var = this.n;
        u64Var.P.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = u64Var.S;
        if (hashSet == null || u64Var.T == null) {
            return;
        }
        int size = hashSet.size() - u64Var.T.size();
        boolean z = true;
        k64 k64Var = new k64(u64Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = u64Var.P.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = u64Var.P.getChildCount();
            map = this.i;
            map2 = this.m;
            if (i >= childCount) {
                break;
            }
            View childAt = u64Var.P.getChildAt(i);
            c84 c84Var = (c84) u64Var.Q.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) map.get(c84Var);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (u64Var.Z * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = u64Var.S;
            if (hashSet2 != null && hashSet2.contains(c84Var)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(u64Var.t0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(u64Var.s0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(u64Var.v0);
            if (!z2) {
                animationSet.setAnimationListener(k64Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            map.remove(c84Var);
            map2.remove(c84Var);
            i++;
        }
        for (Map.Entry entry : map2.entrySet()) {
            c84 c84Var2 = (c84) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) map.get(c84Var2);
            if (u64Var.T.contains(c84Var2)) {
                k05Var = new k05(bitmapDrawable, rect2);
                k05Var.h = 0.0f;
                k05Var.e = u64Var.u0;
                k05Var.d = u64Var.v0;
            } else {
                int i3 = u64Var.Z * size;
                k05 k05Var2 = new k05(bitmapDrawable, rect2);
                k05Var2.g = i3;
                k05Var2.e = u64Var.s0;
                k05Var2.d = u64Var.v0;
                k05Var2.l = new m71(u64Var, c84Var2, false, (byte) 28);
                u64Var.U.add(c84Var2);
                k05Var = k05Var2;
            }
            u64Var.P.i.add(k05Var);
        }
    }
}
