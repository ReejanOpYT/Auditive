package defpackage;

import android.content.Context;
import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n61 {
    public static final rt5 n = m23.o(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
    public static final rt5 o = m23.o(1500000L, 980000L, 750000L, 520000L, 290000L);
    public static final rt5 p = m23.o(2000000L, 1300000L, 1000000L, 860000L, 610000L);
    public static final rt5 q = m23.o(2500000L, 1700000L, 1200000L, 970000L, 680000L);
    public static final rt5 r = m23.o(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
    public static final rt5 s = m23.o(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);
    public static n61 t;
    public final wt5 a;
    public int f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public int m;
    public final az5 b = new az5((byte) 14);
    public final ho6 e = new ho6();
    public final qz6 c = qz6.a;
    public final boolean d = true;

    public n61(Context context, HashMap map) {
        this.a = wt5.a(map);
        if (context == null) {
            this.m = 0;
            this.k = a(0);
            return;
        }
        ls4 ls4VarB = ls4.b(context);
        int iC = ls4VarB.c();
        this.m = iC;
        this.k = a(iC);
        m61 m61Var = new m61(this);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = (CopyOnWriteArrayList) ls4VarB.o;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(m61Var));
        ((Handler) ls4VarB.n).post(new re(ls4VarB, m61Var, (byte) 10));
    }

    public final long a(int i) {
        Integer numValueOf = Integer.valueOf(i);
        wt5 wt5Var = this.a;
        Long l = (Long) wt5Var.get(numValueOf);
        if (l == null) {
            l = (Long) wt5Var.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public final void b(long j, long j2, int i) {
        final long j3;
        final long j4;
        final int i2;
        if (i == 0 && j == 0 && j2 == this.l) {
            return;
        }
        this.l = j2;
        for (final m20 m20Var : (CopyOnWriteArrayList) this.b.i) {
            if (m20Var.c) {
                j3 = j;
                j4 = j2;
                i2 = i;
            } else {
                j3 = j;
                j4 = j2;
                i2 = i;
                m20Var.a.post(new Runnable() { // from class: l20
                    @Override // java.lang.Runnable
                    public final void run() {
                        a61 a61Var = m20Var.b;
                        vn vnVar = a61Var.o;
                        final qa qaVarO = a61Var.O(((m23) vnVar.c).isEmpty() ? null : (u84) pd1.J((m23) vnVar.c));
                        final int i3 = i2;
                        final long j5 = j3;
                        final long j6 = j4;
                        a61Var.S(qaVarO, 1006, new hq3(i3, j5, j6) { // from class: x51
                            public final /* synthetic */ int m;
                            public final /* synthetic */ long n;

                            @Override // defpackage.hq3
                            public final void invoke(Object obj) {
                                ((ra) obj).g(this.i, this.m, this.n);
                            }
                        });
                    }
                });
            }
            i = i2;
            j = j3;
            j2 = j4;
        }
    }
}
