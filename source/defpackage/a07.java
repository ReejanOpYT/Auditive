package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.WorkSpec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a07 {
    public static final String b = pt3.g("SystemJobInfoConverter");
    public final ComponentName a;

    public a07(Context context) {
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JobInfo a(WorkSpec workSpec, int i) {
        int i2;
        cw0 cw0Var = workSpec.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", workSpec.id);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", workSpec.isPeriodic());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.a).setRequiresCharging(cw0Var.b).setRequiresDeviceIdle(cw0Var.c).setExtras(persistableBundle);
        int i3 = cw0Var.a;
        if (Build.VERSION.SDK_INT < 30 || i3 != 6) {
            int iC = oj5.C(i3);
            if (iC == 0) {
                i2 = 0;
            } else if (iC != 1) {
                i2 = 2;
                if (iC != 2) {
                    i2 = 3;
                    if (iC != 3) {
                        i2 = 4;
                        if (iC != 4) {
                            pt3.e().b(b, "API version too low. Cannot convert network type value ".concat(gn4.C(i3)), new Throwable[0]);
                            i2 = 1;
                        }
                    }
                }
            } else {
                i2 = 1;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!cw0Var.c) {
            extras.setBackoffCriteria(workSpec.backoffDelayDuration, workSpec.backoffPolicy == s10.m ? 0 : 1);
        }
        long jMax = Math.max(workSpec.calculateNextRunTime() - System.currentTimeMillis(), 0L);
        if (jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!workSpec.expedited) {
            extras.setImportantWhileForeground(true);
        }
        if (cw0Var.h.a.size() > 0) {
            for (qx0 qx0Var : cw0Var.h.a) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(qx0Var.a, qx0Var.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(cw0Var.f);
            extras.setTriggerContentMaxDelay(cw0Var.g);
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(cw0Var.d);
        extras.setRequiresStorageNotLow(cw0Var.e);
        Object[] objArr = workSpec.runAttemptCount > 0;
        boolean z = jMax > 0;
        if (h90.b() && workSpec.expedited && objArr == false && !z) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
