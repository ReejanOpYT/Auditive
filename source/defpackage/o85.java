package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o85 {
    public static final u84 t = new u84(new Object());
    public final u97 a;
    public final u84 b;
    public final long c;
    public final long d;
    public final int e;
    public final zx1 f;
    public final boolean g;
    public final qd7 h;
    public final he7 i;
    public final List j;
    public final u84 k;
    public final boolean l;
    public final int m;
    public final p85 n;
    public final boolean o;
    public volatile long p;
    public volatile long q;
    public volatile long r;
    public volatile long s;

    public o85(u97 u97Var, u84 u84Var, long j, long j2, int i, zx1 zx1Var, boolean z, qd7 qd7Var, he7 he7Var, List list, u84 u84Var2, boolean z2, int i2, p85 p85Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = u97Var;
        this.b = u84Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = zx1Var;
        this.g = z;
        this.h = qd7Var;
        this.i = he7Var;
        this.j = list;
        this.k = u84Var2;
        this.l = z2;
        this.m = i2;
        this.n = p85Var;
        this.p = j3;
        this.q = j4;
        this.r = j5;
        this.s = j6;
        this.o = z3;
    }

    public static o85 i(he7 he7Var) {
        r97 r97Var = u97.i;
        qd7 qd7Var = qd7.o;
        j23 j23Var = m23.m;
        rt5 rt5Var = rt5.p;
        p85 p85Var = p85.o;
        u84 u84Var = t;
        return new o85(r97Var, u84Var, -9223372036854775807L, 0L, 1, null, false, qd7Var, he7Var, rt5Var, u84Var, false, 0, p85Var, 0L, 0L, 0L, 0L, false);
    }

    public final o85 a() {
        return new o85(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, j(), SystemClock.elapsedRealtime(), this.o);
    }

    public final o85 b(u84 u84Var) {
        return new o85(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, u84Var, this.l, this.m, this.n, this.p, this.q, this.r, this.s, this.o);
    }

    public final o85 c(u84 u84Var, long j, long j2, long j3, long j4, qd7 qd7Var, he7 he7Var, List list) {
        return new o85(this.a, u84Var, j2, j3, this.e, this.f, this.g, qd7Var, he7Var, list, this.k, this.l, this.m, this.n, this.p, j4, j, SystemClock.elapsedRealtime(), this.o);
    }

    public final o85 d(int i, boolean z) {
        return new o85(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, this.n, this.p, this.q, this.r, this.s, this.o);
    }

    public final o85 e(zx1 zx1Var) {
        return new o85(this.a, this.b, this.c, this.d, this.e, zx1Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.s, this.o);
    }

    public final o85 f(p85 p85Var) {
        return new o85(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, p85Var, this.p, this.q, this.r, this.s, this.o);
    }

    public final o85 g(int i) {
        return new o85(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.s, this.o);
    }

    public final o85 h(u97 u97Var) {
        return new o85(u97Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.s, this.o);
    }

    public final long j() {
        long j;
        long j2;
        if (!k()) {
            return this.r;
        }
        do {
            j = this.s;
            j2 = this.r;
        } while (j != this.s);
        return nl7.J(nl7.U(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.n.i)));
    }

    public final boolean k() {
        return this.e == 3 && this.l && this.m == 0;
    }
}
