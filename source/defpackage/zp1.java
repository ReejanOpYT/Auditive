package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zp1 implements bq1 {
    @Override // defpackage.bq1
    public final up1 b(xp1 xp1Var, pc2 pc2Var) {
        if (pc2Var.z == null) {
            return null;
        }
        return new yv1(new tp1(new zj7(), 6001));
    }

    @Override // defpackage.bq1
    public final void e(Looper looper, dc5 dc5Var) {
    }

    @Override // defpackage.bq1
    public final int f(pc2 pc2Var) {
        return pc2Var.z != null ? 1 : 0;
    }
}
