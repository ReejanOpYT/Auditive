package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n88 implements gx5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t54 b;

    public /* synthetic */ n88(t54 t54Var, byte b) {
        this.a = b;
        this.b = t54Var;
    }

    @Override // defpackage.gx5
    public final void a(fx5 fx5Var) {
        byte b = this.a;
        t54 t54Var = this.b;
        v48 v48Var = (v48) fx5Var;
        switch (b) {
            case 0:
                Status statusA = v48Var.a();
                int i = statusA.i;
                if (i != 0) {
                    rt3 rt3Var = t54Var.a;
                    Log.w(rt3Var.a, rt3Var.c("Error fetching queue items, statusCode=" + i + ", statusMessage=" + statusA.m, new Object[0]));
                }
                t54Var.k = null;
                if (!t54Var.h.isEmpty()) {
                    lt5 lt5Var = t54Var.i;
                    j58 j58Var = t54Var.j;
                    lt5Var.removeCallbacks(j58Var);
                    lt5Var.postDelayed(j58Var, 500L);
                }
                break;
            default:
                Status statusA2 = v48Var.a();
                int i2 = statusA2.i;
                if (i2 != 0) {
                    rt3 rt3Var2 = t54Var.a;
                    Log.w(rt3Var2.a, rt3Var2.c("Error fetching queue item ids, statusCode=" + i2 + ", statusMessage=" + statusA2.m, new Object[0]));
                }
                t54Var.l = null;
                if (!t54Var.h.isEmpty()) {
                    lt5 lt5Var2 = t54Var.i;
                    j58 j58Var2 = t54Var.j;
                    lt5Var2.removeCallbacks(j58Var2);
                    lt5Var2.postDelayed(j58Var2, 500L);
                }
                break;
        }
    }
}
