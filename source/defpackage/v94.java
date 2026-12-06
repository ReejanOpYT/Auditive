package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v94 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, sa4 {
    public t94 i;
    public w9 m;
    public pp3 n;

    @Override // defpackage.sa4
    public final boolean D(t94 t94Var) {
        return false;
    }

    @Override // defpackage.sa4
    public final void a(t94 t94Var, boolean z) {
        w9 w9Var;
        if ((z || t94Var == this.i) && (w9Var = this.m) != null) {
            w9Var.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        t94 t94Var = this.i;
        pp3 pp3Var = this.n;
        op3 op3Var = pp3Var.q;
        if (op3Var == null) {
            op3Var = new op3(pp3Var);
            pp3Var.q = op3Var;
        }
        t94Var.q(op3Var.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.n.a(this.i, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        t94 t94Var = this.i;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.m.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.m.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                t94Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return t94Var.performShortcut(i, keyEvent, 0);
    }
}
