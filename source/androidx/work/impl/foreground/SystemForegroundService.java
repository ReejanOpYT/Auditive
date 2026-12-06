package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.aw0;
import defpackage.fn3;
import defpackage.je0;
import defpackage.pt3;
import defpackage.tu7;
import defpackage.tz6;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends fn3 {
    public static final String q = pt3.g("SystemFgService");
    public Handler m;
    public boolean n;
    public tz6 o;
    public NotificationManager p;

    public final void a() {
        this.m = new Handler(Looper.getMainLooper());
        this.p = (NotificationManager) getApplicationContext().getSystemService("notification");
        tz6 tz6Var = new tz6(getApplicationContext());
        this.o = tz6Var;
        if (tz6Var.t != null) {
            pt3.e().d(tz6.u, "A callback already exists.", new Throwable[0]);
        } else {
            tz6Var.t = this;
        }
    }

    @Override // defpackage.fn3, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // defpackage.fn3, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.o.g();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = this.n;
        String str = q;
        if (z) {
            pt3.e().f(str, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.o.g();
            a();
            this.n = false;
        }
        if (intent == null) {
            return 3;
        }
        tz6 tz6Var = this.o;
        tu7 tu7Var = tz6Var.i;
        String str2 = tz6.u;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            pt3.e().f(str2, String.format("Started foreground service %s", intent), new Throwable[0]);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            tz6Var.m.J(new aw0((byte) 4, tz6Var, tu7Var.c, stringExtra, false));
            tz6Var.d(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            tz6Var.d(intent);
            return 3;
        }
        if ("ACTION_CANCEL_WORK".equals(action)) {
            pt3.e().f(str2, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
            String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra2 == null || TextUtils.isEmpty(stringExtra2)) {
                return 3;
            }
            UUID uuidFromString = UUID.fromString(stringExtra2);
            tu7Var.getClass();
            tu7Var.d.J(new je0(tu7Var, uuidFromString, (byte) 0));
            return 3;
        }
        if (!"ACTION_STOP_FOREGROUND".equals(action)) {
            return 3;
        }
        pt3.e().f(str2, "Stopping foreground service", new Throwable[0]);
        SystemForegroundService systemForegroundService = tz6Var.t;
        if (systemForegroundService == null) {
            return 3;
        }
        systemForegroundService.n = true;
        pt3.e().b(str, "All commands completed.", new Throwable[0]);
        systemForegroundService.stopForeground(true);
        systemForegroundService.stopSelf();
        return 3;
    }
}
