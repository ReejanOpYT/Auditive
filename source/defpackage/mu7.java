package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mu7 extends yb4 {
    public final /* synthetic */ byte c = 1;
    public final Context d;

    public mu7(Context context) {
        super(9, 10);
        this.d = context;
    }

    @Override // defpackage.yb4
    public final void a(ke2 ke2Var) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (this.b >= 10) {
                    ke2Var.r(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                ke2Var.n("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    ke2Var.c();
                    try {
                        ke2Var.r(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        ke2Var.r(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        ke2Var.B();
                        ke2Var.j();
                    } catch (Throwable th) {
                        ke2Var.j();
                        throw th;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i2 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    ke2Var.c();
                    try {
                        ke2Var.r(new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                        ke2Var.r(new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                        sharedPreferences2.edit().clear().apply();
                        ke2Var.B();
                        return;
                    } finally {
                        ke2Var.j();
                    }
                }
                return;
        }
    }

    public mu7(Context context, int i, int i2) {
        super(i, i2);
        this.d = context;
    }
}
