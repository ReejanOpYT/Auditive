package defpackage;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e44 implements Handler.Callback {
    public final Handler i;
    public final /* synthetic */ g44 m;

    public e44(g44 g44Var, m34 m34Var) {
        this.m = g44Var;
        Handler handlerN = nl7.n(this);
        this.i = handlerN;
        m34Var.o(this, handlerN);
    }

    public final void a(long j) {
        g44 g44Var = this.m;
        if (this != g44Var.w1 || g44Var.V == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            g44Var.J0 = true;
            return;
        }
        try {
            g44Var.s0(j);
            g44Var.A0(g44Var.q1);
            g44Var.L0.e++;
            g44Var.z0();
            g44Var.a0(j);
        } catch (zx1 e) {
            g44Var.K0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        int i3 = nl7.a;
        a(((((long) i) & 4294967295L) << 32) | (4294967295L & ((long) i2)));
        return true;
    }
}
