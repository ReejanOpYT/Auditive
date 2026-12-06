package defpackage;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bw2 extends sv {
    public final /* synthetic */ cw2 m;

    public bw2(cw2 cw2Var) {
        this.m = cw2Var;
    }

    @Override // defpackage.sv
    public final void j() {
        this.m.e(9);
        vv2 vv2Var = this.m.b;
        synchronized (vv2Var) {
            long j = vv2Var.y;
            long j2 = vv2Var.x;
            if (j < j2) {
                return;
            }
            vv2Var.x = j2 + 1;
            vv2Var.z = System.nanoTime() + 1000000000;
            vv2Var.s.c(new kg1(oj5.o(new StringBuilder(), vv2Var.n, " ping"), vv2Var, (byte) 1), 0L);
        }
    }

    public final void k() throws SocketTimeoutException {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
