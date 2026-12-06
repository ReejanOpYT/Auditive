package androidx.work.impl.model;

import com.auditive.app.playback.resolve.StreamCache;
import com.metrolist.innertubex.sabr.SabrMediaStream;
import defpackage.cw0;
import defpackage.g21;
import defpackage.gn4;
import defpackage.l31;
import defpackage.m17;
import defpackage.oj5;
import defpackage.pg2;
import defpackage.pt3;
import defpackage.ru7;
import defpackage.rx0;
import defpackage.s10;
import defpackage.tz4;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkSpec {
    public static final long SCHEDULE_NOT_REQUESTED_YET = -1;
    private static final String TAG = pt3.g("WorkSpec");
    public static final pg2 WORK_INFO_MAPPER = new m17();
    public long backoffDelayDuration;
    public s10 backoffPolicy;
    public cw0 constraints;
    public boolean expedited;
    public long flexDuration;
    public String id;
    public long initialDelay;
    public l31 input;
    public String inputMergerClassName;
    public long intervalDuration;
    public long minimumRetentionDuration;
    public tz4 outOfQuotaPolicy;
    public l31 output;
    public long periodStartTime;
    public int runAttemptCount;
    public long scheduleRequestedAt;
    public ru7 state;
    public String workerClassName;

    public WorkSpec(WorkSpec workSpec) {
        this.state = ru7.i;
        l31 l31Var = l31.c;
        this.input = l31Var;
        this.output = l31Var;
        this.constraints = cw0.i;
        this.backoffPolicy = s10.i;
        this.backoffDelayDuration = SabrMediaStream.MAX_BACKOFF_MS;
        this.scheduleRequestedAt = -1L;
        this.outOfQuotaPolicy = tz4.i;
        this.id = workSpec.id;
        this.workerClassName = workSpec.workerClassName;
        this.state = workSpec.state;
        this.inputMergerClassName = workSpec.inputMergerClassName;
        this.input = new l31(workSpec.input);
        this.output = new l31(workSpec.output);
        this.initialDelay = workSpec.initialDelay;
        this.intervalDuration = workSpec.intervalDuration;
        this.flexDuration = workSpec.flexDuration;
        cw0 cw0Var = workSpec.constraints;
        cw0 cw0Var2 = new cw0();
        cw0Var2.a = 1;
        cw0Var2.f = -1L;
        cw0Var2.g = -1L;
        cw0Var2.h = new rx0();
        cw0Var2.b = cw0Var.b;
        cw0Var2.c = cw0Var.c;
        cw0Var2.a = cw0Var.a;
        cw0Var2.d = cw0Var.d;
        cw0Var2.e = cw0Var.e;
        cw0Var2.h = cw0Var.h;
        this.constraints = cw0Var2;
        this.runAttemptCount = workSpec.runAttemptCount;
        this.backoffPolicy = workSpec.backoffPolicy;
        this.backoffDelayDuration = workSpec.backoffDelayDuration;
        this.periodStartTime = workSpec.periodStartTime;
        this.minimumRetentionDuration = workSpec.minimumRetentionDuration;
        this.scheduleRequestedAt = workSpec.scheduleRequestedAt;
        this.expedited = workSpec.expedited;
        this.outOfQuotaPolicy = workSpec.outOfQuotaPolicy;
    }

    public long calculateNextRunTime() {
        if (isBackedOff()) {
            s10 s10Var = this.backoffPolicy;
            long j = this.backoffDelayDuration;
            return Math.min(18000000L, s10Var == s10.m ? j * ((long) this.runAttemptCount) : (long) Math.scalb(j, this.runAttemptCount - 1)) + this.periodStartTime;
        }
        if (!isPeriodic()) {
            long jCurrentTimeMillis = this.periodStartTime;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.initialDelay;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j2 = this.periodStartTime;
        long j3 = j2 == 0 ? jCurrentTimeMillis2 + this.initialDelay : j2;
        long j4 = this.flexDuration;
        long j5 = this.intervalDuration;
        if (j4 != j5) {
            return j3 + j5 + (j2 == 0 ? j4 * (-1) : 0L);
        }
        return j3 + (j2 != 0 ? j5 : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && WorkSpec.class == obj.getClass()) {
            WorkSpec workSpec = (WorkSpec) obj;
            if (this.initialDelay != workSpec.initialDelay || this.intervalDuration != workSpec.intervalDuration || this.flexDuration != workSpec.flexDuration || this.runAttemptCount != workSpec.runAttemptCount || this.backoffDelayDuration != workSpec.backoffDelayDuration || this.periodStartTime != workSpec.periodStartTime || this.minimumRetentionDuration != workSpec.minimumRetentionDuration || this.scheduleRequestedAt != workSpec.scheduleRequestedAt || this.expedited != workSpec.expedited || !this.id.equals(workSpec.id) || this.state != workSpec.state || !this.workerClassName.equals(workSpec.workerClassName)) {
                return false;
            }
            String str = this.inputMergerClassName;
            String str2 = workSpec.inputMergerClassName;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            if (this.input.equals(workSpec.input) && this.output.equals(workSpec.output) && this.constraints.equals(workSpec.constraints) && this.backoffPolicy == workSpec.backoffPolicy && this.outOfQuotaPolicy == workSpec.outOfQuotaPolicy) {
                return true;
            }
        }
        return false;
    }

    public boolean hasConstraints() {
        return !cw0.i.equals(this.constraints);
    }

    public int hashCode() {
        int iD = gn4.d((this.state.hashCode() + (this.id.hashCode() * 31)) * 31, 31, this.workerClassName);
        String str = this.inputMergerClassName;
        int iHashCode = (this.output.hashCode() + ((this.input.hashCode() + ((iD + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        long j = this.initialDelay;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.intervalDuration;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.flexDuration;
        int iHashCode2 = (this.backoffPolicy.hashCode() + ((((this.constraints.hashCode() + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31) + this.runAttemptCount) * 31)) * 31;
        long j4 = this.backoffDelayDuration;
        int i3 = (iHashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.periodStartTime;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.minimumRetentionDuration;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.scheduleRequestedAt;
        return this.outOfQuotaPolicy.hashCode() + ((((i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.expedited ? 1 : 0)) * 31);
    }

    public boolean isBackedOff() {
        return this.state == ru7.i && this.runAttemptCount > 0;
    }

    public boolean isPeriodic() {
        return this.intervalDuration != 0;
    }

    public void setBackoffDelayDuration(long j) {
        if (j > 18000000) {
            pt3.e().h(TAG, "Backoff delay duration exceeds maximum value", new Throwable[0]);
            j = 18000000;
        }
        if (j < 10000) {
            pt3.e().h(TAG, "Backoff delay duration less than minimum value", new Throwable[0]);
            j = 10000;
        }
        this.backoffDelayDuration = j;
    }

    public void setPeriodic(long j, long j2) {
        if (j < 900000) {
            pt3.e().h(TAG, "Interval duration lesser than minimum allowed value; Changed to 900000", new Throwable[0]);
            j = 900000;
        }
        if (j2 < StreamCache.UNKNOWN_URL_TTL_MS) {
            pt3.e().h(TAG, "Flex duration lesser than minimum allowed value; Changed to 300000", new Throwable[0]);
            j2 = 300000;
        }
        if (j2 > j) {
            pt3.e().h(TAG, g21.l(j, "Flex duration greater than interval duration; Changed to "), new Throwable[0]);
            j2 = j;
        }
        this.intervalDuration = j;
        this.flexDuration = j2;
    }

    public String toString() {
        return oj5.o(new StringBuilder("{WorkSpec: "), this.id, "}");
    }

    public void setPeriodic(long j) {
        if (j < 900000) {
            pt3.e().h(TAG, "Interval duration lesser than minimum allowed value; Changed to 900000", new Throwable[0]);
            j = 900000;
        }
        setPeriodic(j, j);
    }

    public WorkSpec(String str, String str2) {
        this.state = ru7.i;
        l31 l31Var = l31.c;
        this.input = l31Var;
        this.output = l31Var;
        this.constraints = cw0.i;
        this.backoffPolicy = s10.i;
        this.backoffDelayDuration = SabrMediaStream.MAX_BACKOFF_MS;
        this.scheduleRequestedAt = -1L;
        this.outOfQuotaPolicy = tz4.i;
        this.id = str;
        this.workerClassName = str2;
    }
}
