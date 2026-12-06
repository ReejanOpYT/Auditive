package androidx.glance.session;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.bb6;
import defpackage.cq3;
import defpackage.cy0;
import defpackage.da7;
import defpackage.dq3;
import defpackage.dy0;
import defpackage.ed0;
import defpackage.fb6;
import defpackage.gz3;
import defpackage.hs6;
import defpackage.l31;
import defpackage.mj6;
import defpackage.mt;
import defpackage.n91;
import defpackage.nn2;
import defpackage.nz0;
import defpackage.tt4;
import defpackage.vz0;
import defpackage.wb6;
import defpackage.wg1;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SessionWorker extends CoroutineWorker {
    public final WorkerParameters t;
    public final bb6 u;
    public final da7 v;
    public final nz0 w;
    public final String x;

    public SessionWorker(Context context, WorkerParameters workerParameters, bb6 bb6Var, da7 da7Var, nz0 nz0Var) {
        super(context, workerParameters);
        this.t = workerParameters;
        this.u = bb6Var;
        this.v = da7Var;
        this.w = nz0Var;
        l31 l31Var = this.m.b;
        bb6Var.getClass();
        Object obj = l31Var.a.get("KEY");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            this.x = str;
        } else {
            ed0.l("SessionWorker must be started with a key");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object h(dy0 dy0Var) throws Throwable {
        wb6 wb6Var;
        if (dy0Var instanceof wb6) {
            wb6Var = (wb6) dy0Var;
            int i = wb6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                wb6Var.n = i - Integer.MIN_VALUE;
            } else {
                wb6Var = new wb6(this, dy0Var);
            }
        } else {
            wb6Var = new wb6(this, dy0Var);
        }
        Object objR = wb6Var.i;
        int i2 = wb6Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(objR);
            this.v.getClass();
            hs6 hs6Var = nn2.E;
            tt4 tt4Var = new tt4((Object) this, cy0Var, (byte) 17);
            wb6Var.n = 1;
            objR = mj6.r(hs6Var, tt4Var, wb6Var);
            vz0 vz0Var = vz0.i;
            if (objR == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objR);
        }
        dq3 dq3Var = (dq3) objR;
        if (dq3Var != null) {
            return dq3Var;
        }
        HashMap map = new HashMap();
        map.put("TIMEOUT_EXIT_REASON", Boolean.TRUE);
        l31 l31Var = new l31(map);
        l31.b(l31Var);
        return new cq3(l31Var);
    }

    @Override // androidx.work.CoroutineWorker
    public final nz0 i() {
        return this.w;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters) {
        this(context, workerParameters, fb6.a, null, null, 24, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SessionWorker(Context context, WorkerParameters workerParameters, bb6 bb6Var, da7 da7Var, nz0 nz0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        bb6 bb6Var2 = (i & 4) != 0 ? fb6.a : bb6Var;
        da7 da7Var2 = (i & 8) != 0 ? new da7() : da7Var;
        if ((i & 16) != 0) {
            n91 n91Var = wg1.a;
            nz0Var = gz3.a;
        }
        this(context, workerParameters, bb6Var2, da7Var2, nz0Var);
    }
}
