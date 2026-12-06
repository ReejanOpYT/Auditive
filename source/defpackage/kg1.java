package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kg1 extends k27 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kg1(Object obj, String str, byte b) {
        super(str, true);
        this.e = b;
        this.f = obj;
    }

    @Override // defpackage.k27
    public final long a() {
        int i = 0;
        switch (this.e) {
            case 0:
                mg1 mg1Var = (mg1) this.f;
                synchronized (mg1Var) {
                    if (mg1Var.v && !mg1Var.w) {
                        try {
                            mg1Var.F();
                        } catch (IOException unused) {
                            mg1Var.x = true;
                        }
                        try {
                            if (mg1Var.r()) {
                                mg1Var.C();
                                mg1Var.s = 0;
                            }
                        } catch (IOException unused2) {
                            mg1Var.y = true;
                            mg1Var.q = new tp5(new n50());
                        }
                        break;
                    }
                }
                return -1L;
            case 1:
                vv2 vv2Var = (vv2) this.f;
                vv2Var.getClass();
                try {
                    vv2Var.H.r(2, 0, false);
                    break;
                } catch (IOException e) {
                    vv2Var.c(2, 2, e);
                }
                return -1L;
            case 2:
                ap1 ap1Var = (ap1) this.f;
                long jNanoTime = System.nanoTime();
                long j = Long.MIN_VALUE;
                bq5 bq5Var = null;
                int i2 = 0;
                for (bq5 bq5Var2 : (ConcurrentLinkedQueue) ap1Var.e) {
                    bq5Var2.getClass();
                    synchronized (bq5Var2) {
                        if (ap1Var.b(bq5Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - bq5Var2.q;
                            if (j2 > j) {
                                bq5Var = bq5Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = ap1Var.b;
                if (j < j3 && i <= ap1Var.a) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                bq5Var.getClass();
                synchronized (bq5Var) {
                    if (!bq5Var.p.isEmpty()) {
                        return 0L;
                    }
                    if (bq5Var.q + j != jNanoTime) {
                        return 0L;
                    }
                    bq5Var.j = true;
                    ((ConcurrentLinkedQueue) ap1Var.e).remove(bq5Var);
                    Socket socket = bq5Var.d;
                    socket.getClass();
                    ml7.e(socket);
                    if (!((ConcurrentLinkedQueue) ap1Var.e).isEmpty()) {
                        return 0L;
                    }
                    ((q27) ap1Var.c).a();
                    return 0L;
                }
            default:
                ((qf2) this.f).b();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kg1(String str, Object obj, byte b) {
        super(str, true);
        this.e = b;
        this.f = obj;
    }
}
