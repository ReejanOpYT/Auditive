package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rk implements Drawable.Callback {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ rk(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                ((uk) obj).invalidateSelf();
                break;
            default:
                drawable.getClass();
                lp1 lp1Var = (lp1) obj;
                r35 r35Var = lp1Var.q;
                r35Var.setValue(Integer.valueOf(((Number) r35Var.getValue()).intValue() + 1));
                Drawable drawable2 = lp1Var.p;
                Lazy lazy = mp1.a;
                lp1Var.r.setValue(new en6((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : ic6.d(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.i) {
            case 0:
                ((uk) this.m).scheduleSelf(runnable, j);
                break;
            default:
                drawable.getClass();
                runnable.getClass();
                ((Handler) mp1.a.getValue()).postAtTime(runnable, j);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.i) {
            case 0:
                ((uk) this.m).unscheduleSelf(runnable);
                break;
            default:
                drawable.getClass();
                runnable.getClass();
                ((Handler) mp1.a.getValue()).removeCallbacks(runnable);
                break;
        }
    }
}
