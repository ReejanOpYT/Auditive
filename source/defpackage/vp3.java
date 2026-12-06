package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vp3 implements View.OnTouchListener {
    public final /* synthetic */ wp3 i;

    public vp3(wp3 wp3Var) {
        this.i = wp3Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        wp3 wp3Var = this.i;
        tp3 tp3Var = wp3Var.C;
        Handler handler = wp3Var.G;
        eo eoVar = wp3Var.K;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && eoVar != null && eoVar.isShowing() && x >= 0 && x < eoVar.getWidth() && y >= 0 && y < eoVar.getHeight()) {
            handler.postDelayed(tp3Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(tp3Var);
        return false;
    }
}
