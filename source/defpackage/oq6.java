package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oq6 {
    public final sf2 a;
    public boolean c;
    public s5 h;
    public nq6 i;
    public final AtomicReference b = new AtomicReference(null);
    public final yg4 d = new yg4(this, 12);
    public final ch5 e = new ch5(this, 24);
    public final qm4 f = new qm4(new nq6[16]);
    public final Object g = new Object();
    public long j = -1;

    public oq6(sf2 sf2Var) {
        this.a = sf2Var;
    }

    public final void a() {
        synchronized (this.g) {
            qm4 qm4Var = this.f;
            Object[] objArr = qm4Var.i;
            int i = qm4Var.n;
            for (int i2 = 0; i2 < i; i2++) {
                nq6 nq6Var = (nq6) objArr[i2];
                nq6Var.e.a();
                nq6Var.f.a();
                nq6Var.l.a();
                nq6Var.m.clear();
            }
        }
    }

    public final boolean b() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.g) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        gt0.b("Unexpected notification");
                        lo0.n();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.g) {
                qm4 qm4Var = this.f;
                Object[] objArr = qm4Var.i;
                int i = qm4Var.n;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((nq6) objArr[i2]).a(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Object obj, sf2 sf2Var, qf2 qf2Var) {
        qm4 qm4Var;
        Object obj2;
        nq6 nq6Var;
        boolean z;
        nq6 nq6Var2;
        long j;
        long j2;
        nq6 nq6Var3;
        wp6 pf7Var;
        long j3;
        xl4 xl4Var;
        int i;
        long j4;
        xl4 xl4Var2;
        long jH = ic6.h();
        synchronized (this.g) {
            qm4Var = this.f;
            Object[] objArr = qm4Var.i;
            int i2 = qm4Var.n;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((nq6) obj2).a == sf2Var) {
                    break;
                } else {
                    i3++;
                }
            }
            nq6Var = (nq6) obj2;
            z = true;
            if (nq6Var == null) {
                sf2Var.getClass();
                kh7.f(1, sf2Var);
                nq6Var = new nq6(sf2Var);
                qm4Var.b(nq6Var);
            }
            nq6Var2 = this.i;
            j = this.j;
        }
        Object obj3 = qm4Var;
        if (j != -1) {
            obj3 = qm4Var;
            if (j != jH) {
                String name = Thread.currentThread().getName();
                StringBuilder sbT = gn4.t(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
                sbT.append(jH);
                sbT.append(", name=");
                sbT.append(name);
                sbT.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
                ui5.a(sbT.toString());
                obj3 = sbT;
            }
        }
        try {
            synchronized (this.g) {
                try {
                    this.i = nq6Var;
                    this.j = jH;
                } catch (Throwable th) {
                    th = th;
                    j2 = obj3;
                }
            }
            ch5 ch5Var = this.e;
            Object obj4 = nq6Var.b;
            xl4 xl4Var3 = nq6Var.c;
            int i4 = nq6Var.d;
            nq6Var.b = obj;
            nq6Var.c = (xl4) nq6Var.f.g(obj);
            if (nq6Var.d == -1) {
                nq6Var.d = Long.hashCode(bq6.h().g());
            }
            ch2 ch2Var = nq6Var.i;
            qm4 qm4VarA = jq6.a();
            try {
                qm4VarA.b(ch2Var);
                if (ch5Var == null) {
                    qf2Var.b();
                    nq6Var3 = nq6Var;
                } else {
                    wp6 wp6Var = (wp6) bq6.b.w();
                    if (wp6Var instanceof pf7) {
                        nq6Var3 = nq6Var;
                        if (((pf7) wp6Var).t == ic6.h()) {
                            sf2 sf2Var2 = ((pf7) wp6Var).r;
                            sf2 sf2Var3 = ((pf7) wp6Var).s;
                            try {
                                ((pf7) wp6Var).r = bq6.i(ch5Var, sf2Var2, true);
                                ((pf7) wp6Var).s = sf2Var3;
                                qf2Var.b();
                                ((pf7) wp6Var).r = sf2Var2;
                                ((pf7) wp6Var).s = sf2Var3;
                            } catch (Throwable th2) {
                                ((pf7) wp6Var).r = sf2Var2;
                                ((pf7) wp6Var).s = sf2Var3;
                                throw th2;
                            }
                        }
                    } else {
                        nq6Var3 = nq6Var;
                    }
                    if (wp6Var == null || (wp6Var instanceof om4)) {
                        pf7Var = new pf7(wp6Var instanceof om4 ? (om4) wp6Var : null, ch5Var, null, true, false);
                    } else {
                        pf7Var = wp6Var.u(ch5Var);
                    }
                    try {
                        wp6 wp6VarJ = pf7Var.j();
                        try {
                            qf2Var.b();
                            wp6.q(wp6VarJ);
                            pf7Var.c();
                        } catch (Throwable th3) {
                            try {
                                wp6.q(wp6VarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    pf7Var.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    qm4VarA.l(qm4VarA.n - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                qm4VarA.l(qm4VarA.n - 1);
                nq6 nq6Var4 = nq6Var3;
                Object obj5 = nq6Var4.b;
                obj5.getClass();
                int i5 = nq6Var4.d;
                xl4 xl4Var4 = nq6Var4.c;
                if (xl4Var4 != null) {
                    try {
                        long[] jArr = xl4Var4.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j5 = jArr[i6];
                                boolean z2 = z;
                                xl4 xl4Var5 = xl4Var4;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j5 & 255) < 128) {
                                            i = i8;
                                            int i9 = (i6 << 3) + i;
                                            j4 = j5;
                                            xl4Var2 = xl4Var5;
                                            Object obj6 = xl4Var2.b[i9];
                                            j3 = j;
                                            try {
                                                boolean z3 = xl4Var2.c[i9] != i5 ? z2 : false;
                                                if (z3) {
                                                    nq6Var4.c(obj5, obj6);
                                                }
                                                if (z3) {
                                                    xl4Var2.f(i9);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = j3;
                                                synchronized (this.g) {
                                                    this.i = nq6Var2;
                                                    this.j = j2;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            i = i8;
                                            j4 = j5;
                                            xl4Var2 = xl4Var5;
                                            j3 = j;
                                        }
                                        i8 = i + 1;
                                        long j6 = j3;
                                        xl4Var5 = xl4Var2;
                                        j5 = j4 >> 8;
                                        j = j6;
                                    }
                                    xl4Var = xl4Var5;
                                    j3 = j;
                                    if (i7 != 8) {
                                        break;
                                    }
                                } else {
                                    xl4Var = xl4Var5;
                                    j3 = j;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                xl4Var4 = xl4Var;
                                z = z2;
                                j = j3;
                            }
                        } else {
                            j3 = j;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j3 = j;
                        j2 = j3;
                        synchronized (this.g) {
                            this.i = nq6Var2;
                            this.j = j2;
                            throw th;
                        }
                    }
                } else {
                    j3 = j;
                }
                nq6Var4.b = obj4;
                nq6Var4.c = xl4Var3;
                nq6Var4.d = i4;
                synchronized (this.g) {
                    this.i = nq6Var2;
                    this.j = j3;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            j2 = j;
        }
    }

    public final void d() {
        yg4 yg4Var = this.d;
        bq6.b(bq6.a);
        synchronized (bq6.c) {
            bq6.h = on0.C0(bq6.h, yg4Var);
        }
        this.h = new s5((Object) yg4Var, (byte) 23);
    }
}
