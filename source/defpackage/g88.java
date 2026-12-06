package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g88 {
    public static final rt3 j = new rt3("ClientCastAnalytics", null);
    public static boolean k = true;
    public final ab6 a;
    public final e68 b;
    public final t48 c;
    public Long e;
    public q84 g;
    public g68 h;
    public int i = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public g88(Context context, j28 j28Var, ab6 ab6Var, e68 e68Var, t48 t48Var) {
        this.a = ab6Var;
        this.b = e68Var;
        this.c = t48Var;
    }

    public final void a(final da8 da8Var, final int i) {
        this.f.execute(new Runnable() { // from class: g78
            @Override // java.lang.Runnable
            public final void run() {
                sc0 sc0Var;
                g88 g88Var = this.i;
                da8 da8Var2 = da8Var;
                short s = i;
                g68 g68Var = g88Var.h;
                if (g68Var == null) {
                    return;
                }
                synchronized (g68Var) {
                    n27 n27Var = new n27();
                    j28 j28Var = g68Var.a;
                    m27 m27VarB = m27.b();
                    m27VarB.d = new w58(j28Var, (byte) 2);
                    m27VarB.c = (short) 4501;
                    sc0 sc0VarC = j28Var.c(0, m27VarB.a());
                    sc0VarC.e(new f68(n27Var));
                    ((vw) sc0VarC.n).g(new h88((Executor) o27.a, (hx4) new f68(n27Var)));
                    sc0VarC.w();
                    g68Var.c.postDelayed(new xd((Object) n27Var, (byte) 26), g68Var.b * 1000);
                    sc0Var = n27Var.a;
                }
                sc0Var.e(new an5(g88Var, da8Var2, s));
            }
        });
    }
}
