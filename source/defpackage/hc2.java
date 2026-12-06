package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hc2 implements Runnable {
    public static final String o = pt3.g("ForceStopRunnable");
    public static final long p = 315360000000L;
    public final Context i;
    public final tu7 m;
    public int n = 0;

    public hc2(Context context, tu7 tu7Var) {
        this.i = context.getApplicationContext();
        this.m = tu7Var;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = h90.b() ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + p;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b5  */
    public final void a() {
        boolean z;
        String string;
        String str = b07.p;
        Context context = this.i;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList<JobInfo> arrayListE = b07.e(context, jobScheduler);
        tu7 tu7Var = this.m;
        ArrayList arrayListD = tu7Var.c.u().d();
        HashSet hashSet = new HashSet(arrayListE != null ? arrayListE.size() : 0);
        if (arrayListE != null && !arrayListE.isEmpty()) {
            for (JobInfo jobInfo : arrayListE) {
                PersistableBundle extras = jobInfo.getExtras();
                if (extras != null) {
                    try {
                        if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                            string = extras.getString("EXTRA_WORK_SPEC_ID");
                        } else {
                            string = null;
                        }
                    } catch (NullPointerException unused) {
                    }
                } else {
                    string = null;
                }
                if (TextUtils.isEmpty(string)) {
                    b07.c(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(string);
                }
            }
        }
        Iterator it = arrayListD.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains((String) it.next())) {
                    pt3.e().b(b07.p, "Reconciling jobs", new Throwable[0]);
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            WorkDatabase workDatabase = tu7Var.c;
            workDatabase.c();
            try {
                WorkSpecDao workSpecDaoX = workDatabase.x();
                Iterator it2 = arrayListD.iterator();
                while (it2.hasNext()) {
                    workSpecDaoX.b(-1L, (String) it2.next());
                }
                workDatabase.q();
                workDatabase.n();
            } catch (Throwable th) {
                workDatabase.n();
                throw th;
            }
        }
        WorkDatabase workDatabase2 = tu7Var.c;
        WorkSpecDao workSpecDaoX2 = workDatabase2.x();
        WorkProgressDao workProgressDaoW = workDatabase2.w();
        workDatabase2.c();
        try {
            ArrayList<WorkSpec> arrayListI = workSpecDaoX2.i();
            boolean zIsEmpty = arrayListI.isEmpty();
            if (!zIsEmpty) {
                for (WorkSpec workSpec : arrayListI) {
                    workSpecDaoX2.r(ru7.i, workSpec.id);
                    workSpecDaoX2.b(-1L, workSpec.id);
                }
            }
            workProgressDaoW.m();
            workDatabase2.q();
            workDatabase2.n();
            boolean z2 = !zIsEmpty || z;
            Long l = ((WorkDatabase) tu7Var.g.m).t().l("reschedule_needed");
            String str2 = o;
            if (l != null && l.longValue() == 1) {
                pt3.e().b(str2, "Rescheduling Workers.", new Throwable[0]);
                tu7Var.c();
                p44 p44Var = tu7Var.g;
                p44Var.getClass();
                ((WorkDatabase) p44Var.m).t().n(new Preference("reschedule_needed", false));
                return;
            }
            try {
                int i = h90.b() ? 570425344 : 536870912;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
                if (Build.VERSION.SDK_INT < 30) {
                    if (broadcast == null) {
                        c(context);
                        pt3.e().b(str2, "Application was force-stopped, rescheduling.", new Throwable[0]);
                        tu7Var.c();
                        return;
                    }
                    if (z2) {
                        pt3.e().b(str2, "Found unfinished work, scheduling it.", new Throwable[0]);
                        u26.a(tu7Var.b, tu7Var.c, tu7Var.e);
                    }
                }
                if (broadcast != null) {
                    broadcast.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i2 = 0; i2 < historicalProcessExitReasons.size(); i2++) {
                        if (gc2.g(historicalProcessExitReasons.get(i2)).getReason() == 10) {
                            pt3.e().b(str2, "Application was force-stopped, rescheduling.", new Throwable[0]);
                            tu7Var.c();
                            return;
                        }
                    }
                }
                if (z2) {
                    pt3.e().b(str2, "Found unfinished work, scheduling it.", new Throwable[0]);
                    u26.a(tu7Var.b, tu7Var.c, tu7Var.e);
                }
            } catch (IllegalArgumentException | SecurityException e) {
                pt3.e().h(str2, "Ignoring exception", e);
            }
        } catch (Throwable th2) {
            workDatabase2.n();
            throw th2;
        }
    }

    public final boolean b() {
        this.m.b.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = o;
        if (zIsEmpty) {
            pt3.e().b(str, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        int i = vk5.a;
        String processName = Application.getProcessName();
        boolean zEquals = !TextUtils.isEmpty(null) ? TextUtils.equals(processName, null) : TextUtils.equals(processName, this.i.getApplicationInfo().processName);
        pt3.e().b(str, "Is default app process = " + zEquals, new Throwable[0]);
        return zEquals;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = o;
        tu7 tu7Var = this.m;
        try {
            if (!b()) {
                tu7Var.b();
                return;
            }
            while (true) {
                nu7.a(this.i);
                pt3.e().b(str, "Performing cleanup operations.", new Throwable[0]);
                try {
                    a();
                    tu7Var.b();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i >= 3) {
                        pt3.e().d(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                        tu7Var.b.getClass();
                        throw illegalStateException;
                    }
                    long j = ((long) i) * 300;
                    pt3.e().b(str, "Retrying after " + j, e);
                    try {
                        Thread.sleep(((long) this.n) * 300);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (Throwable th) {
            tu7Var.b();
            throw th;
        }
    }
}
