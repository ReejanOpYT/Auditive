package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t20 implements u31 {
    public final boolean i;
    public final ArrayList m = new ArrayList(1);
    public int n;
    public y31 o;

    public t20(boolean z) {
        this.i = z;
    }

    public final void b(int i) {
        y31 y31Var = this.o;
        int i2 = nl7.a;
        for (int i3 = 0; i3 < this.n; i3++) {
            n61 n61Var = (n61) this.m.get(i3);
            boolean z = this.i;
            synchronized (n61Var) {
                rt5 rt5Var = n61.n;
                if (z && (y31Var.i & 8) != 8) {
                    n61Var.h += (long) i;
                }
            }
        }
    }

    public final void c() {
        y31 y31Var = this.o;
        int i = nl7.a;
        for (int i2 = 0; i2 < this.n; i2++) {
            n61 n61Var = (n61) this.m.get(i2);
            boolean z = this.i;
            synchronized (n61Var) {
                try {
                    rt5 rt5Var = n61.n;
                    if (z && (y31Var.i & 8) != 8) {
                        l5.j(n61Var.f > 0);
                        n61Var.c.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i3 = (int) (jElapsedRealtime - n61Var.g);
                        n61Var.i += (long) i3;
                        long j = n61Var.j;
                        long j2 = n61Var.h;
                        n61Var.j = j + j2;
                        if (i3 > 0) {
                            n61Var.e.a((int) Math.sqrt(j2), (j2 * 8000.0f) / i3);
                            if (n61Var.i >= 2000 || n61Var.j >= 524288) {
                                n61Var.k = (long) n61Var.e.k();
                            }
                            n61Var.b(n61Var.h, n61Var.k, i3);
                            n61Var.g = jElapsedRealtime;
                            n61Var.h = 0L;
                        }
                        n61Var.f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.o = null;
    }

    public final void e() {
        for (int i = 0; i < this.n; i++) {
            ((n61) this.m.get(i)).getClass();
        }
    }

    public final void h(y31 y31Var) {
        this.o = y31Var;
        for (int i = 0; i < this.n; i++) {
            n61 n61Var = (n61) this.m.get(i);
            boolean z = this.i;
            synchronized (n61Var) {
                try {
                    rt5 rt5Var = n61.n;
                    if (z && (y31Var.i & 8) != 8) {
                        if (n61Var.f == 0) {
                            n61Var.c.getClass();
                            n61Var.g = SystemClock.elapsedRealtime();
                        }
                        n61Var.f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.u31
    public final void w(n61 n61Var) {
        n61Var.getClass();
        ArrayList arrayList = this.m;
        if (arrayList.contains(n61Var)) {
            return;
        }
        arrayList.add(n61Var);
        this.n++;
    }
}
