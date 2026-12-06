package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j58 extends TimerTask {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ j58(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResultY;
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                m58 m58Var = (m58) obj;
                su5 su5Var = m58Var.e;
                su5Var.A(m58Var.a);
                su5Var.b.postDelayed(this, m58Var.b);
                break;
            default:
                t54 t54Var = (t54) obj;
                ArrayDeque arrayDeque = t54Var.h;
                if (!arrayDeque.isEmpty() && t54Var.k == null && t54Var.b != 0) {
                    su5 su5Var2 = t54Var.c;
                    int[] iArrD = zg0.d(arrayDeque);
                    su5Var2.getClass();
                    fd1.l();
                    if (su5Var2.z()) {
                        c48 c48Var = new c48(su5Var2, iArrD);
                        su5.B(c48Var);
                        basePendingResultY = c48Var;
                    } else {
                        basePendingResultY = su5.y();
                    }
                    t54Var.k = basePendingResultY;
                    basePendingResultY.f(new n88(t54Var, (byte) 0));
                    arrayDeque.clear();
                }
                break;
        }
    }
}
