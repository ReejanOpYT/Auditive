package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class vr1 extends ur1 {
    @Override // defpackage.tr1
    public void b(oz6 oz6Var, oz6 oz6Var2, Window window, View view, boolean z, boolean z2) {
        rl6 zs7Var;
        oz6Var.getClass();
        oz6Var2.getClass();
        window.getClass();
        view.getClass();
        pk6.q(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        p44 p44Var = new p44(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            zs7Var = new bt7(window, p44Var);
        } else {
            zs7Var = i >= 30 ? new zs7(window, p44Var) : new ys7(window, p44Var);
        }
        zs7Var.s(!z);
        zs7Var.r(true ^ z2);
    }
}
