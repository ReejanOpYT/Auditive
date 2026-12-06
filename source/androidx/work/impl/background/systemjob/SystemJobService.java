package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.PersistableBundle;
import android.text.TextUtils;
import defpackage.ax1;
import defpackage.bp7;
import defpackage.ed0;
import defpackage.gn4;
import defpackage.oj5;
import defpackage.pt3;
import defpackage.tu7;
import defpackage.uu6;
import defpackage.wk5;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements ax1 {
    public static final String n = pt3.g("SystemJobService");
    public tu7 i;
    public final HashMap m = new HashMap();

    @Override // defpackage.ax1
    public final void c(String str, boolean z) {
        JobParameters jobParameters;
        pt3.e().b(n, oj5.l(str, " executed on JobScheduler"), new Throwable[0]);
        synchronized (this.m) {
            jobParameters = (JobParameters) this.m.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            tu7 tu7VarA = tu7.a(getApplicationContext());
            this.i = tu7VarA;
            tu7VarA.f.a(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                ed0.l("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            } else {
                pt3.e().h(n, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        tu7 tu7Var = this.i;
        if (tu7Var != null) {
            tu7Var.f.e(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string;
        if (this.i == null) {
            pt3.e().b(n, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        try {
            PersistableBundle extras = jobParameters.getExtras();
            string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
        }
        if (TextUtils.isEmpty(string)) {
            pt3.e().d(n, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.m) {
            try {
                if (this.m.containsKey(string)) {
                    pt3.e().b(n, "Job is already being executed by SystemJobService: " + string, new Throwable[0]);
                    return false;
                }
                pt3.e().b(n, "onStartJob for " + string, new Throwable[0]);
                this.m.put(string, jobParameters);
                bp7 bp7Var = new bp7((byte) 7);
                if (jobParameters.getTriggeredContentUris() != null) {
                    bp7Var.n = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    bp7Var.m = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                jobParameters.getNetwork();
                this.i.d(string, bp7Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        String string;
        boolean zContains;
        if (this.i == null) {
            pt3.e().b(n, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        try {
            PersistableBundle extras = jobParameters.getExtras();
            string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
        }
        if (TextUtils.isEmpty(string)) {
            pt3.e().d(n, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        pt3.e().b(n, gn4.p("onStopJob for ", string), new Throwable[0]);
        synchronized (this.m) {
            this.m.remove(string);
        }
        tu7 tu7Var = this.i;
        tu7Var.d.J(new uu6(tu7Var, string, false));
        wk5 wk5Var = this.i.f;
        synchronized (wk5Var.v) {
            zContains = wk5Var.t.contains(string);
        }
        return !zContains;
    }
}
