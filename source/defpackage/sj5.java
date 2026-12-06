package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sj5 implements ok3 {
    public final int a;
    public final dm0 b;
    public final sf2 c;
    public dw0 d;
    public qw6 e;
    public yi3 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public rj5 l;
    public boolean m;
    public long n;
    public long o;
    public long p = qf4.a();
    public boolean q;
    public final /* synthetic */ eg1 r;

    public sj5(eg1 eg1Var, int i, dm0 dm0Var, sf2 sf2Var) {
        this.r = eg1Var;
        this.a = i;
        this.b = dm0Var;
        this.c = sf2Var;
    }

    @Override // defpackage.ok3
    public final void a() {
        this.m = true;
    }

    public final void b() {
        yi3 yi3Var = this.f;
        if (yi3Var != null) {
            switch (yi3Var.a) {
                case 0:
                    break;
                default:
                    ri3 ri3VarB = yi3Var.b();
                    if ((ri3VarB != null ? ri3VarB.f : null) != null) {
                        yi3Var.b.g(yi3Var.c);
                    }
                    break;
            }
        }
        this.f = null;
        qw6 qw6Var = this.e;
        if (qw6Var != null) {
            qw6Var.a();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(hx6 hx6Var) {
        boolean zD;
        if (!this.r.i) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(hx6Var);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(hx6Var);
        }
        Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
        return zD;
    }

    @Override // defpackage.ok3
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0160  */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    public final boolean d(hx6 hx6Var) {
        ?? r10;
        qw6 qw6VarE;
        int i = this.a;
        long j = i;
        Trace.setCounter("compose:lazy:prefetch:execute:item", j);
        bk3 bk3Var = (bk3) ((ak3) this.r.n).b.b();
        if (!this.h) {
            int iA = bk3Var.a();
            if (i >= 0 && i < iA) {
                Object objC = bk3Var.c(i);
                Object obj = this.j;
                if (obj != null && !objC.equals(obj)) {
                    b();
                    return false;
                }
                Object objD = bk3Var.d(i);
                dm0 dm0Var = this.b;
                t00 t00Var = (t00) dm0Var.o;
                if (dm0Var.n != objD || t00Var == null) {
                    jm4 jm4Var = (jm4) dm0Var.m;
                    Object objG = jm4Var.g(objD);
                    Object obj2 = objG;
                    if (objG == null) {
                        t00 t00Var2 = new t00();
                        t00Var2.e = -1;
                        jm4Var.m(objD, t00Var2);
                        obj2 = t00Var2;
                    }
                    t00Var = (t00) obj2;
                    dm0Var.n = objD;
                    dm0Var.o = t00Var;
                }
                e();
                long jA = hx6Var.a();
                this.n = jA;
                this.p = qf4.a();
                this.o = 0L;
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
                if (!e()) {
                    if (g(this.n, t00Var.a + t00Var.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            f(objC, objD, t00Var);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!e()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!g(this.n, t00Var.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        yi3 yi3Var = this.f;
                        if (yi3Var == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        switch (yi3Var.a) {
                            case 0:
                                qw6VarE = yi3Var.b.e(yi3Var.c);
                                break;
                            default:
                                zi3 zi3Var = yi3Var.b;
                                ri3 ri3VarB = yi3Var.b();
                                if (ri3VarB != null) {
                                    zi3Var.a(ri3VarB, false);
                                }
                                qw6VarE = zi3Var.e(yi3Var.c);
                                break;
                        }
                        this.e = qw6VarE;
                        this.f = null;
                        this.i = true;
                        Trace.endSection();
                        h();
                        t00Var.c = t00.a(this.o, t00Var.c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                byte b = 4;
                if (!this.k) {
                    if (this.n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        qw6 qw6Var = this.e;
                        if (qw6Var == null) {
                            throw g21.e("Should precompose before resolving nested prefetch states");
                        }
                        at5 at5Var = new at5();
                        qw6Var.b(new kd(at5Var, b));
                        List list = (List) at5Var.i;
                        this.l = list != null ? new rj5(this, list) : null;
                        this.k = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                rj5 rj5Var = this.l;
                if (rj5Var != null) {
                    int i2 = t00Var.e;
                    boolean z = this.m;
                    List[] listArr = rj5Var.b;
                    int i3 = rj5Var.c;
                    List list2 = rj5Var.a;
                    if (i3 < list2.size()) {
                        if (rj5Var.f.h) {
                            f43.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list2.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((pk3) list2.get(i4)).d = i2;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (rj5Var.c < list2.size()) {
                                try {
                                    if (listArr[rj5Var.c] == null) {
                                        if (hx6Var.a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = rj5Var.c;
                                        pk3 pk3Var = (pk3) list2.get(i5);
                                        sf2 sf2Var = pk3Var.a;
                                        nk3 nk3Var = new nk3(pk3Var, pk3Var.d);
                                        sf2Var.invoke(nk3Var);
                                        ArrayList arrayList = nk3Var.b;
                                        pk3Var.f = arrayList.size();
                                        listArr[i5] = arrayList;
                                    }
                                    List list3 = listArr[rj5Var.c];
                                    list3.getClass();
                                    while (rj5Var.d < list3.size()) {
                                        sj5 sj5Var = (sj5) list3.get(rj5Var.d);
                                        if (z) {
                                            sj5 sj5Var2 = sj5Var != null ? sj5Var : null;
                                            if (sj5Var2 != null) {
                                                r10 = 1;
                                                sj5Var2.m = true;
                                            } else {
                                                r10 = 1;
                                            }
                                        } else {
                                            r10 = 1;
                                        }
                                        rj5Var.e = r10;
                                        if (sj5Var.c(hx6Var)) {
                                            Trace.endSection();
                                            return r10;
                                        }
                                        rj5Var.d += r10;
                                    }
                                    rj5Var.d = 0;
                                    rj5Var.c++;
                                    b = b;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                rj5 rj5Var2 = this.l;
                if (rj5Var2 != null && rj5Var2.e) {
                    h();
                    Trace.setCounter("compose:lazy:prefetch:execute:item", j);
                    rj5 rj5Var3 = this.l;
                    if (rj5Var3 != null) {
                        rj5Var3.e = false;
                    }
                }
                dw0 dw0Var = this.d;
                if (!this.g && dw0Var != null) {
                    if (!g(this.n, t00Var.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = dw0Var.a;
                        if (this.h) {
                            f43.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            f43.a("Request was already measured!");
                        }
                        this.g = true;
                        qw6 qw6Var2 = this.e;
                        if (qw6Var2 == null) {
                            throw g21.e("performComposition() must be called before performMeasure()");
                        }
                        int iC = qw6Var2.c();
                        for (int i6 = 0; i6 < iC; i6++) {
                            qw6Var2.d(i6, j2);
                        }
                        Trace.endSection();
                        h();
                        t00Var.d = t00.a(this.o, t00Var.d);
                        sf2 sf2Var2 = this.c;
                        if (sf2Var2 != null) {
                            sf2Var2.invoke(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                rj5 rj5Var4 = this.l;
                if (this.g && this.k && rj5Var4 != null) {
                    List list4 = rj5Var4.a;
                    int size2 = list4.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((pk3) list4.get(i7)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = t00Var.e;
                    t00Var.e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list4.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((pk3) list4.get(i9)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        t00Var.d = 0L;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final boolean e() {
        yi3 yi3Var;
        return this.i || ((yi3Var = this.f) != null && yi3Var.c());
    }

    public final void f(Object obj, Object obj2, t00 t00Var) {
        yi3 yi3Var;
        yi3 yi3Var2 = this.f;
        byte b = 0;
        if (yi3Var2 == null) {
            eg1 eg1Var = this.r;
            gg2 gg2VarA = ((ak3) eg1Var.n).a(obj, this.a, obj2);
            zi3 zi3VarA = ((rw6) eg1Var.m).a();
            if (zi3VarA.i.J()) {
                zi3VarA.l(obj, gg2VarA, true);
                yi3Var = new yi3(zi3VarA, obj, (byte) 1);
            } else {
                yi3Var = new yi3(zi3VarA, obj, b);
            }
            yi3Var2 = yi3Var;
            this.f = yi3Var2;
            this.j = obj;
        }
        this.q = false;
        while (!yi3Var2.c() && !this.q) {
            y51 y51Var = new y51((Object) this, (Object) t00Var, (byte) 11);
            switch (yi3Var2.a) {
                case 0:
                    break;
                default:
                    ri3 ri3VarB = yi3Var2.b();
                    m55 m55Var = ri3VarB != null ? ri3VarB.f : null;
                    if (m55Var == null || m55Var.c()) {
                        break;
                    } else {
                        wp6 wp6VarK = ek6.k();
                        sf2 sf2VarE = wp6VarK != null ? wp6VarK.e() : null;
                        wp6 wp6VarP = ek6.p(wp6VarK);
                        try {
                            m55Var.e(y51Var);
                            ek6.t(wp6VarK, wp6VarP, sf2VarE);
                            break;
                        } catch (Throwable th) {
                            try {
                                ri3VarB.getClass();
                                throw th;
                            } catch (Throwable th2) {
                                ek6.t(wp6VarK, wp6VarP, sf2VarE);
                                throw th2;
                            }
                        }
                    }
                    break;
            }
        }
        h();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            t00Var.b = t00.a(j, t00Var.b);
        } else {
            t00Var.a = t00.a(j, t00Var.a);
        }
    }

    public final boolean g(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void h() {
        long jT;
        long jA = qf4.a();
        long j = this.p;
        long j2 = Long.MAX_VALUE;
        if (((j - 1) | 1) != Long.MAX_VALUE) {
            jT = (1 | (jA - 1)) == Long.MAX_VALUE ? ad1.t(jA) : ad1.I(jA, j);
        } else if (jA == j) {
            b98 b98Var = tq1.m;
            jT = 0;
        } else {
            jT = tq1.j(ad1.t(j));
        }
        long j3 = jT >> 1;
        b98 b98Var2 = tq1.m;
        if ((((int) jT) & 1) == 0) {
            j2 = j3;
        } else if (j3 <= 9223372036854L) {
            j2 = j3 < -9223372036854L ? Long.MIN_VALUE : j3 * 1000000;
        }
        this.o = j2;
        long j4 = this.n - j2;
        this.n = j4;
        this.p = jA;
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j4);
    }

    public final String toString() {
        dw0 dw0Var = this.d;
        boolean zE = e();
        boolean z = this.g;
        boolean z2 = this.h;
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append(dw0Var);
        sb.append(", isComposed = ");
        gn4.B(sb, zE, ", isMeasured = ", z, ", isCanceled = ");
        return oj5.m(" }", z2, sb);
    }
}
