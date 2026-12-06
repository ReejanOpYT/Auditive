package defpackage;

import android.app.Notification;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uz6 implements Runnable {
    public final /* synthetic */ int i;
    public final /* synthetic */ Notification m;
    public final /* synthetic */ int n;
    public final /* synthetic */ SystemForegroundService o;

    public uz6(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.o = systemForegroundService;
        this.i = i;
        this.m = notification;
        this.n = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.startForeground(this.i, this.m, this.n);
    }
}
