package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m61 {
    public final /* synthetic */ n61 a;

    public final void a(int i) {
        n61 n61Var = this.a;
        synchronized (n61Var) {
            int i2 = n61Var.m;
            if (i2 == 0 || n61Var.d) {
                if (i2 == i) {
                    return;
                }
                n61Var.m = i;
                if (i != 1 && i != 0 && i != 8) {
                    n61Var.k = n61Var.a(i);
                    n61Var.c.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    n61Var.b(n61Var.h, n61Var.k, n61Var.f > 0 ? (int) (jElapsedRealtime - n61Var.g) : 0);
                    n61Var.g = jElapsedRealtime;
                    n61Var.h = 0L;
                    n61Var.j = 0L;
                    n61Var.i = 0L;
                    ho6 ho6Var = n61Var.e;
                    ((ArrayList) ho6Var.f).clear();
                    ho6Var.b = -1;
                    ho6Var.c = 0;
                    ho6Var.d = 0;
                }
            }
        }
    }
}
