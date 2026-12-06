package defpackage;

import android.util.Log;
import java.util.HashSet;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d68 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ e68 m;

    public /* synthetic */ d68(e68 e68Var, byte b) {
        this.i = b;
        this.m = e68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        e68 e68Var = this.m;
        switch (b) {
            case 0:
                e68Var.getClass();
                w58 w58Var = new w58(e68Var);
                ab6 ab6Var = e68Var.f;
                fd1.o(ab6Var);
                ab6Var.a(w58Var);
                break;
            default:
                rt3 rt3Var = e68.g;
                Log.i(rt3Var.a, rt3Var.c("transfer with type = %d has timed out", 0));
                rt3Var.b("notify failed transfer with type = %d, reason = %d", 0, Integer.valueOf(Token.ASSIGN_LOGICAL_OR));
                for (q88 q88Var : new HashSet(e68Var.b)) {
                    switch (q88Var.a) {
                        case 0:
                            rt3 rt3Var2 = w88.i;
                            w88.i.b("onTransferFailed with type = %d and reason = %d", 0, Integer.valueOf(Token.ASSIGN_LOGICAL_OR));
                            w88 w88Var = (w88) q88Var.b;
                            w88Var.e();
                            e98 e98Var = w88Var.c;
                            a98 a98Var = w88Var.g;
                            g88 g88Var = w88Var.a;
                            ca8 ca8VarB = e98Var.b(a98Var);
                            w98 w98VarM = x98.m(ca8VarB.c());
                            w98VarM.a();
                            ((x98) w98VarM.m).v();
                            w98VarM.a();
                            ((x98) w98VarM.m).w();
                            ca8VarB.d((x98) w98VarM.b());
                            g88Var.a((da8) ca8VarB.b(), 232);
                            break;
                        default:
                            j68 j68Var = new j68(11);
                            j68Var.a = Integer.valueOf(Token.ASSIGN_LOGICAL_OR);
                            xn0 xn0Var = (xn0) q88Var.b;
                            j68Var.b = Boolean.valueOf(((t48) xn0Var.n).f == 2);
                            xn0Var.O(new k68(j68Var));
                            break;
                    }
                }
                e68Var.a();
                break;
        }
    }
}
