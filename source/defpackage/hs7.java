package defpackage;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hs7 extends is7 {
    public final WindowInsetsAnimation e;

    public hs7(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static c73 f(WindowInsetsAnimation.Bounds bounds) {
        return c73.c(bounds.getUpperBound());
    }

    public static c73 g(WindowInsetsAnimation.Bounds bounds) {
        return c73.c(bounds.getLowerBound());
    }

    public static void h(View view, hn0 hn0Var) {
        view.setWindowInsetsAnimationCallback(hn0Var != null ? new gs7(hn0Var) : null);
    }

    @Override // defpackage.is7
    public final float a() {
        return this.e.getAlpha();
    }

    @Override // defpackage.is7
    public final long b() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.is7
    public final float c() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.is7
    public final int d() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.is7
    public final void e(float f) {
        this.e.setFraction(f);
    }
}
