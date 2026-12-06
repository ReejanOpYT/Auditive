package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qg3 {
    public final Object a = new Object();
    public long b;

    public final void a() {
        synchronized (this.a) {
            this.b = SystemClock.elapsedRealtime() + 2000;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, dy0 dy0Var) {
        pg3 pg3Var;
        long jElapsedRealtime;
        if (dy0Var instanceof pg3) {
            pg3Var = (pg3) dy0Var;
            int i = pg3Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pg3Var.n = i - Integer.MIN_VALUE;
            } else {
                pg3Var = new pg3(this, dy0Var);
            }
        } else {
            pg3Var = new pg3(this, dy0Var);
        }
        Object obj = pg3Var.i;
        vz0 vz0Var = vz0.i;
        int i2 = pg3Var.n;
        if (i2 == 0) {
            mt.R(obj);
            synchronized (this.a) {
                jElapsedRealtime = this.b - SystemClock.elapsedRealtime();
                if (jElapsedRealtime < 0) {
                    jElapsedRealtime = 0;
                }
            }
            if (jElapsedRealtime > 0) {
                long jMin = Math.min(jElapsedRealtime, j);
                pg3Var.n = 1;
                if (jb1.r(jMin, pg3Var) == vz0Var) {
                    return vz0Var;
                }
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Boolean.TRUE;
    }
}
