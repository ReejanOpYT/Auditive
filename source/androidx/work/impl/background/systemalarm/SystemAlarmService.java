package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import defpackage.fn3;
import defpackage.iq7;
import defpackage.nz6;
import defpackage.pt3;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends fn3 {
    public static final String o = pt3.g("SystemAlarmService");
    public nz6 m;
    public boolean n;

    public final void a() {
        this.n = true;
        pt3.e().b(o, "All commands completed in dispatcher", new Throwable[0]);
        String str = iq7.a;
        HashMap map = new HashMap();
        WeakHashMap weakHashMap = iq7.b;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                pt3.e().h(iq7.a, String.format("WakeLock held for %s", map.get(wakeLock)), new Throwable[0]);
            }
        }
        stopSelf();
    }

    @Override // defpackage.fn3, android.app.Service
    public final void onCreate() {
        super.onCreate();
        nz6 nz6Var = new nz6(this);
        this.m = nz6Var;
        if (nz6Var.u != null) {
            pt3.e().d(nz6.v, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            nz6Var.u = this;
        }
        this.n = false;
    }

    @Override // defpackage.fn3, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.n = true;
        this.m.d();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.n) {
            pt3.e().f(o, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.m.d();
            nz6 nz6Var = new nz6(this);
            this.m = nz6Var;
            if (nz6Var.u != null) {
                pt3.e().d(nz6.v, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
            } else {
                nz6Var.u = this;
            }
            this.n = false;
        }
        if (intent == null) {
            return 3;
        }
        this.m.a(intent, i2);
        return 3;
    }
}
