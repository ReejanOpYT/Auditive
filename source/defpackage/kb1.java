package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kb1 implements iu7, ax1 {
    public static final String u = pt3.g("DelayMetCommandHandler");
    public final Context i;
    public final int m;
    public final String n;
    public final nz6 o;
    public final ju7 p;
    public PowerManager.WakeLock s;
    public boolean t = false;
    public byte r = 0;
    public final Object q = new Object();

    public kb1(Context context, int i, String str, nz6 nz6Var) {
        this.i = context;
        this.m = i;
        this.o = nz6Var;
        this.n = str;
        this.p = new ju7(context, nz6Var.m, this);
    }

    public final void a() {
        synchronized (this.q) {
            try {
                this.p.c();
                this.o.n.b(this.n);
                PowerManager.WakeLock wakeLock = this.s;
                if (wakeLock != null && wakeLock.isHeld()) {
                    pt3.e().b(u, "Releasing wakelock " + this.s + " for WorkSpec " + this.n, new Throwable[0]);
                    this.s.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        StringBuilder sb = new StringBuilder();
        String str = this.n;
        sb.append(str);
        sb.append(" (");
        sb.append(this.m);
        sb.append(")");
        this.s = iq7.a(this.i, sb.toString());
        pt3 pt3VarE = pt3.e();
        PowerManager.WakeLock wakeLock = this.s;
        String str2 = u;
        pt3VarE.b(str2, "Acquiring wakelock " + wakeLock + " for WorkSpec " + str, new Throwable[0]);
        this.s.acquire();
        WorkSpec workSpecN = this.o.p.c.x().n(str);
        if (workSpecN == null) {
            d();
            return;
        }
        boolean zHasConstraints = workSpecN.hasConstraints();
        this.t = zHasConstraints;
        if (zHasConstraints) {
            this.p.b(Collections.singletonList(workSpecN));
        } else {
            pt3.e().b(str2, gn4.p("No constraints for ", str), new Throwable[0]);
            f(Collections.singletonList(str));
        }
    }

    @Override // defpackage.ax1
    public final void c(String str, boolean z) {
        pt3.e().b(u, "onExecuted " + str + ", " + z, new Throwable[0]);
        a();
        int i = this.m;
        nz6 nz6Var = this.o;
        Context context = this.i;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            intent.putExtra("KEY_WORKSPEC_ID", this.n);
            nz6Var.e(new yo(nz6Var, intent, i, (byte) 1));
        }
        if (this.t) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            nz6Var.e(new yo(nz6Var, intent2, i, (byte) 1));
        }
    }

    public final void d() {
        synchronized (this.q) {
            try {
                if (this.r < 2) {
                    this.r = (byte) 2;
                    pt3 pt3VarE = pt3.e();
                    String str = u;
                    pt3VarE.b(str, "Stopping work for WorkSpec " + this.n, new Throwable[0]);
                    Context context = this.i;
                    String str2 = this.n;
                    Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                    intent.setAction("ACTION_STOP_WORK");
                    intent.putExtra("KEY_WORKSPEC_ID", str2);
                    nz6 nz6Var = this.o;
                    nz6Var.e(new yo(nz6Var, intent, this.m, (byte) 1));
                    if (this.o.o.d(this.n)) {
                        pt3.e().b(str, "WorkSpec " + this.n + " needs to be rescheduled", new Throwable[0]);
                        Context context2 = this.i;
                        String str3 = this.n;
                        Intent intent2 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent2.setAction("ACTION_SCHEDULE_WORK");
                        intent2.putExtra("KEY_WORKSPEC_ID", str3);
                        nz6 nz6Var2 = this.o;
                        nz6Var2.e(new yo(nz6Var2, intent2, this.m, (byte) 1));
                    } else {
                        pt3.e().b(str, "Processor does not have WorkSpec " + this.n + ". No need to reschedule ", new Throwable[0]);
                    }
                } else {
                    pt3.e().b(u, "Already stopped work for " + this.n, new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.iu7
    public final void e(ArrayList arrayList) {
        d();
    }

    @Override // defpackage.iu7
    public final void f(List list) {
        if (list.contains(this.n)) {
            synchronized (this.q) {
                try {
                    if (this.r == 0) {
                        this.r = (byte) 1;
                        pt3.e().b(u, "onAllConstraintsMet for " + this.n, new Throwable[0]);
                        if (this.o.o.g(this.n, null)) {
                            this.o.n.a(this.n, this);
                        } else {
                            a();
                        }
                    } else {
                        pt3.e().b(u, "Already started work for " + this.n, new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
