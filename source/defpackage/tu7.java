package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.auditive.app.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tu7 {
    public static tu7 j;
    public static tu7 k;
    public static final Object l;
    public final Context a;
    public final nu0 b;
    public final WorkDatabase c;
    public final dm0 d;
    public final List e;
    public final wk5 f;
    public final p44 g;
    public boolean h;
    public BroadcastReceiver.PendingResult i;

    static {
        pt3.g("WorkManagerImpl");
        j = null;
        k = null;
        l = new Object();
    }

    public tu7(Context context, nu0 nu0Var, dm0 dm0Var) {
        oy5 oy5VarM;
        boolean z = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Context applicationContext = context.getApplicationContext();
        pa6 pa6Var = (pa6) dm0Var.m;
        char c = 0;
        if (z) {
            applicationContext.getClass();
            oy5VarM = new oy5(applicationContext, WorkDatabase.class, null);
            oy5VarM.i = true;
        } else {
            String str = nu7.a;
            oy5VarM = nb1.m(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            oy5VarM.h = new vf(applicationContext, c);
        }
        pa6Var.getClass();
        oy5VarM.f = pa6Var;
        oy5VarM.d.add(new lu7());
        oy5VarM.a(dr7.U0);
        oy5VarM.a(new mu7(applicationContext, 2, 3));
        oy5VarM.a(dr7.V0);
        oy5VarM.a(dr7.W0);
        oy5VarM.a(new mu7(applicationContext, 5, 6));
        oy5VarM.a(dr7.X0);
        oy5VarM.a(dr7.Y0);
        oy5VarM.a(dr7.Z0);
        oy5VarM.a(new mu7(applicationContext));
        oy5VarM.a(new mu7(applicationContext, 10, 11));
        oy5VarM.a(dr7.a1);
        oy5VarM.n = false;
        oy5VarM.o = true;
        WorkDatabase workDatabase = (WorkDatabase) oy5VarM.b();
        Context applicationContext2 = context.getApplicationContext();
        pt3 pt3Var = new pt3(nu0Var.f);
        synchronized (pt3.class) {
            pt3.m = pt3Var;
        }
        String str2 = u26.a;
        b07 b07Var = new b07(applicationContext2, this);
        x05.a(applicationContext2, SystemJobService.class, true);
        pt3.e().b(u26.a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        List listAsList = Arrays.asList(b07Var, new zn2(applicationContext2, nu0Var, dm0Var, this));
        wk5 wk5Var = new wk5(context, nu0Var, dm0Var, workDatabase, listAsList);
        Context applicationContext3 = context.getApplicationContext();
        this.a = applicationContext3;
        this.b = nu0Var;
        this.d = dm0Var;
        this.c = workDatabase;
        this.e = listAsList;
        this.f = wk5Var;
        this.g = new p44((Object) workDatabase, (byte) 12);
        this.h = false;
        if (applicationContext3.isDeviceProtectedStorage()) {
            ed0.l("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        this.d.J(new hc2(applicationContext3, this));
    }

    public static tu7 a(Context context) {
        tu7 tu7Var;
        Object obj = l;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        tu7Var = j;
                        if (tu7Var == null) {
                            tu7Var = k;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return tu7Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (tu7Var != null) {
            return tu7Var;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public final void b() {
        synchronized (l) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        ArrayList arrayListE;
        String str = b07.p;
        Context context = this.a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListE = b07.e(context, jobScheduler)) != null && !arrayListE.isEmpty()) {
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                b07.c(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.c;
        workDatabase.x().s();
        u26.a(this.b, workDatabase, this.e);
    }

    public final void d(String str, bp7 bp7Var) {
        aw0 aw0Var = new aw0((byte) 3);
        aw0Var.m = this;
        aw0Var.n = str;
        aw0Var.o = bp7Var;
        this.d.J(aw0Var);
    }
}
