package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qc2 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ rc2 m;

    public /* synthetic */ qc2(rc2 rc2Var, byte b) {
        this.i = b;
        this.m = rc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        rc2 rc2Var = this.m;
        switch (b) {
            case 0:
                ViewParent parent = rc2Var.o.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                rc2Var.a();
                View view = rc2Var.o;
                if (view.isEnabled() && !view.isLongClickable() && rc2Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    rc2Var.r = true;
                    break;
                }
                break;
        }
    }
}
