package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nz6 implements ax1 {
    public static final String v = pt3.g("SystemAlarmDispatcher");
    public final Context i;
    public final dm0 m;
    public final zu7 n;
    public final wk5 o;
    public final tu7 p;
    public final fp0 q;
    public final Handler r;
    public final ArrayList s;
    public Intent t;
    public SystemAlarmService u;

    public nz6(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.i = applicationContext;
        this.q = new fp0(applicationContext);
        this.n = new zu7();
        tu7 tu7VarA = tu7.a(systemAlarmService);
        this.p = tu7VarA;
        wk5 wk5Var = tu7VarA.f;
        this.o = wk5Var;
        this.m = tu7VarA.d;
        wk5Var.a(this);
        this.s = new ArrayList();
        this.t = null;
        this.r = new Handler(Looper.getMainLooper());
    }

    public final void a(Intent intent, int i) {
        pt3 pt3VarE = pt3.e();
        String str = v;
        pt3VarE.b(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            pt3.e().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.s) {
                try {
                    Iterator it = this.s.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.s) {
            try {
                boolean zIsEmpty = this.s.isEmpty();
                this.s.add(intent);
                if (zIsEmpty) {
                    f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        if (this.r.getLooper().getThread() == Thread.currentThread()) {
            return;
        }
        ed0.l("Needs to be invoked on the main thread.");
    }

    @Override // defpackage.ax1
    public final void c(String str, boolean z) {
        String str2 = fp0.o;
        Intent intent = new Intent(this.i, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        e(new yo(this, intent, 0, (byte) 1));
    }

    public final void d() {
        pt3.e().b(v, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.o.e(this);
        ScheduledExecutorService scheduledExecutorService = this.n.a;
        if (!scheduledExecutorService.isShutdown()) {
            scheduledExecutorService.shutdownNow();
        }
        this.u = null;
    }

    public final void e(Runnable runnable) {
        this.r.post(runnable);
    }

    public final void f() {
        b();
        PowerManager.WakeLock wakeLockA = iq7.a(this.i, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.p.d.J(new mz6(this, (byte) 0));
        } finally {
            wakeLockA.release();
        }
    }
}
