package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yo implements Runnable {
    public final /* synthetic */ byte i;
    public final int m;
    public final Object n;
    public final Object o;

    public yo(SystemForegroundService systemForegroundService, int i, Notification notification) {
        this.i = (byte) 2;
        this.o = systemForegroundService;
        this.m = i;
        this.n = notification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.i) {
            case 0:
                ((TextView) this.n).setTypeface((Typeface) this.o, this.m);
                return;
            case 1:
                ((nz6) this.n).a((Intent) this.o, this.m);
                return;
            case 2:
                ((SystemForegroundService) this.o).p.notify(this.m, (Notification) this.n);
                return;
            default:
                x58 x58Var = (x58) this.n;
                w74 w74Var = (w74) this.o;
                int i = this.m;
                synchronized (x58Var.g) {
                    x58Var.q(w74Var, i);
                    break;
                }
                return;
        }
    }

    public /* synthetic */ yo(Object obj, Object obj2, int i, byte b) {
        this.i = b;
        this.n = obj;
        this.o = obj2;
        this.m = i;
    }
}
