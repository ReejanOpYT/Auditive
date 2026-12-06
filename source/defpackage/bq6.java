package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bq6 {
    public static final gk6 a = new gk6(4);
    public static final q84 b = new q84((byte) 21);
    public static final Object c = new Object();
    public static aq6 d;
    public static long e;
    public static final zi f;
    public static final ie2 g;
    public static List h;
    public static List i;
    public static final zm2 j;
    public static final ow k;

    static {
        aq6 aq6Var = aq6.p;
        d = aq6Var;
        e = 2L;
        zi ziVar = new zi();
        ziVar.d = new long[16];
        ziVar.b = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        ziVar.e = iArr;
        f = ziVar;
        ie2 ie2Var = new ie2((byte) 12);
        ie2Var.n = new int[16];
        ie2Var.o = new tq7[16];
        g = ie2Var;
        pt1 pt1Var = pt1.i;
        h = pt1Var;
        i = pt1Var;
        long j2 = e;
        e = 1 + j2;
        zm2 zm2Var = new zm2(j2, aq6Var, null, new l32((byte) 19));
        d = d.g(zm2Var.b);
        j = zm2Var;
        k = new ow(0);
    }

    public static final aq6 a(aq6 aq6Var, long j2, long j3) {
        while (ua3.y(j2, j3) < 0) {
            aq6Var = aq6Var.g(j2);
            j2++;
        }
        return aq6Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0090 A[LOOP:1: B:30:0x0056->B:43:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0093 A[EDGE_INSN: B:58:0x0093->B:44:0x0093 BREAK  A[LOOP:1: B:30:0x0056->B:43:0x0090], SYNTHETIC] */
    public static final Object b(sf2 sf2Var) {
        km4 km4Var;
        Object objU;
        zm2 zm2Var = j;
        synchronized (c) {
            try {
                km4Var = zm2Var.h;
                if (km4Var != null) {
                    k.addAndGet(1);
                }
                objU = u(zm2Var, sf2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (km4Var != null) {
            try {
                List list = h;
                r26 r26Var = new r26(km4Var);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((gg2) list.get(i2)).invoke(r26Var, zm2Var);
                }
                k.addAndGet(-1);
            } catch (Throwable th2) {
                k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (c) {
            d();
            if (km4Var != null) {
                Object[] objArr = km4Var.b;
                long[] jArr = km4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    p((mu6) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objU;
    }

    public static final void c() {
        b(a);
    }

    public static final void d() {
        ie2 ie2Var = g;
        int i2 = ie2Var.m;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            tq7 tq7Var = ((tq7[]) ie2Var.o)[i3];
            Object obj = tq7Var != null ? tq7Var.get() : null;
            if (obj != null && o((mu6) obj)) {
                if (i4 != i3) {
                    ((tq7[]) ie2Var.o)[i4] = tq7Var;
                    int[] iArr = (int[]) ie2Var.n;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((tq7[]) ie2Var.o)[i5] = null;
            ((int[]) ie2Var.n)[i5] = 0;
        }
        if (i4 != i2) {
            ie2Var.m = i4;
        }
    }

    public static final wp6 e(wp6 wp6Var, sf2 sf2Var, boolean z) {
        boolean z2 = wp6Var instanceof om4;
        if (z2 || wp6Var == null) {
            return new pf7(z2 ? (om4) wp6Var : null, sf2Var, null, false, z);
        }
        return new qf7(wp6Var, sf2Var, false, z);
    }

    public static final ou6 f(ou6 ou6Var) {
        ou6 ou6VarR;
        wp6 wp6VarH = h();
        ou6 ou6VarR2 = r(ou6Var, wp6VarH.g(), wp6VarH.d());
        if (ou6VarR2 != null) {
            return ou6VarR2;
        }
        synchronized (c) {
            wp6 wp6VarH2 = h();
            ou6VarR = r(ou6Var, wp6VarH2.g(), wp6VarH2.d());
        }
        if (ou6VarR != null) {
            return ou6VarR;
        }
        q();
        throw null;
    }

    public static final ou6 g(ou6 ou6Var, wp6 wp6Var) {
        ou6 ou6VarR;
        ou6 ou6VarR2 = r(ou6Var, wp6Var.g(), wp6Var.d());
        if (ou6VarR2 != null) {
            return ou6VarR2;
        }
        synchronized (c) {
            ou6VarR = r(ou6Var, wp6Var.g(), wp6Var.d());
        }
        if (ou6VarR != null) {
            return ou6VarR;
        }
        q();
        throw null;
    }

    public static final wp6 h() {
        wp6 wp6Var = (wp6) b.w();
        return wp6Var == null ? j : wp6Var;
    }

    public static final sf2 i(sf2 sf2Var, sf2 sf2Var2, boolean z) {
        if (!z) {
            sf2Var2 = null;
        }
        if (sf2Var == null || sf2Var2 == null || sf2Var == sf2Var2) {
            return sf2Var == null ? sf2Var2 : sf2Var;
        }
        return new qw2(sf2Var, sf2Var2, (byte) 1);
    }

    public static final sf2 j(sf2 sf2Var, sf2 sf2Var2) {
        if (sf2Var == null || sf2Var2 == null || sf2Var == sf2Var2) {
            return sf2Var == null ? sf2Var2 : sf2Var;
        }
        return new qw2(sf2Var, sf2Var2, (byte) 2);
    }

    public static final ou6 k(ou6 ou6Var, mu6 mu6Var) {
        long j2 = e;
        zi ziVar = f;
        if (ziVar.a > 0) {
            j2 = ((long[]) ziVar.d)[0];
        }
        long j3 = j2 - 1;
        ou6 ou6Var2 = null;
        ou6 ou6Var3 = null;
        for (ou6 ou6VarA = mu6Var.a(); ou6VarA != null; ou6VarA = ou6VarA.b) {
            long j4 = ou6VarA.a;
            if (j4 != 0) {
                if (j4 != 0 && ua3.y(j4, j3) <= 0 && !aq6.p.d(j4)) {
                    if (ou6Var3 != null) {
                        if (ua3.y(ou6VarA.a, ou6Var3.a) >= 0) {
                            ou6Var2 = ou6Var3;
                            break;
                        }
                        break;
                    }
                    ou6Var3 = ou6VarA;
                }
            }
            ou6Var2 = ou6VarA;
            break;
        }
        if (ou6Var2 != null) {
            ou6Var2.a = Long.MAX_VALUE;
            return ou6Var2;
        }
        ou6 ou6VarB = ou6Var.b(Long.MAX_VALUE);
        ou6VarB.b = mu6Var.a();
        mu6Var.f(ou6VarB);
        return ou6VarB;
    }

    public static final void l(wp6 wp6Var, mu6 mu6Var) {
        wp6Var.t(wp6Var.h() + 1);
        sf2 sf2VarI = wp6Var.i();
        if (sf2VarI != null) {
            sf2VarI.invoke(mu6Var);
        }
    }

    public static final HashMap m(long j2, om4 om4Var, aq6 aq6Var) {
        long[] jArr;
        aq6 aq6Var2;
        long[] jArr2;
        int i2;
        int i3;
        ou6 ou6VarR;
        km4 km4VarX = om4Var.x();
        if (km4VarX != null) {
            long jG = om4Var.g();
            aq6 aq6VarF = om4Var.d().g(jG).f(om4Var.j);
            Object[] objArr = km4VarX.b;
            long[] jArr3 = km4VarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                mu6 mu6Var = (mu6) objArr[(i4 << 3) + i7];
                                ou6 ou6VarA = mu6Var.a();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                ou6 ou6VarR2 = r(ou6VarA, j2, aq6Var);
                                if (ou6VarR2 != null && (ou6VarR = r(ou6VarA, jG, aq6VarF)) != null && !ou6VarR2.equals(ou6VarR)) {
                                    ou6 ou6VarR3 = r(ou6VarA, jG, om4Var.d());
                                    if (ou6VarR3 == null) {
                                        q();
                                        throw null;
                                    }
                                    ou6 ou6VarB = mu6Var.b(ou6VarR, ou6VarR2, ou6VarR3);
                                    if (ou6VarB == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(ou6VarR2, ou6VarB);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            aq6VarF = aq6VarF;
                        }
                        jArr = jArr3;
                        aq6Var2 = aq6VarF;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        aq6Var2 = aq6VarF;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    aq6VarF = aq6Var2;
                }
            }
        }
        return null;
    }

    public static final ou6 n(ou6 ou6Var, nu6 nu6Var, wp6 wp6Var, ou6 ou6Var2) {
        ou6 ou6VarK;
        if (wp6Var.f()) {
            wp6Var.n(nu6Var);
        }
        long jG = wp6Var.g();
        if (ou6Var2.a == jG) {
            return ou6Var2;
        }
        synchronized (c) {
            ou6VarK = k(ou6Var, nu6Var);
        }
        ou6VarK.a = jG;
        wp6Var.n(nu6Var);
        return ou6VarK;
    }

    public static final boolean o(mu6 mu6Var) {
        ou6 ou6Var;
        long j2 = e;
        zi ziVar = f;
        if (ziVar.a > 0) {
            j2 = ((long[]) ziVar.d)[0];
        }
        ou6 ou6Var2 = null;
        ou6 ou6VarA = null;
        int i2 = 0;
        for (ou6 ou6VarA2 = mu6Var.a(); ou6VarA2 != null; ou6VarA2 = ou6VarA2.b) {
            long j3 = ou6VarA2.a;
            if (j3 != 0) {
                if (ua3.y(j3, j2) >= 0) {
                    i2++;
                } else if (ou6Var2 == null) {
                    i2++;
                    ou6Var2 = ou6VarA2;
                } else {
                    if (ua3.y(ou6VarA2.a, ou6Var2.a) < 0) {
                        ou6Var = ou6Var2;
                        ou6Var2 = ou6VarA2;
                    } else {
                        ou6Var = ou6VarA2;
                    }
                    if (ou6VarA == null) {
                        ou6VarA = mu6Var.a();
                        ou6 ou6Var3 = ou6VarA;
                        while (true) {
                            if (ou6VarA == null) {
                                ou6VarA = ou6Var3;
                                break;
                            }
                            if (ua3.y(ou6VarA.a, j2) >= 0) {
                                break;
                            }
                            if (ua3.y(ou6Var3.a, ou6VarA.a) < 0) {
                                ou6Var3 = ou6VarA;
                            }
                            ou6VarA = ou6VarA.b;
                        }
                    }
                    ou6Var2.a = 0L;
                    ou6Var2.a(ou6VarA);
                    ou6Var2 = ou6Var;
                }
            }
        }
        return i2 > 1;
    }

    public static final void p(mu6 mu6Var) {
        if (o(mu6Var)) {
            ie2 ie2Var = g;
            int i2 = ie2Var.m;
            int iIdentityHashCode = System.identityHashCode(mu6Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = ie2Var.m - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) ie2Var.n)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        tq7 tq7Var = ((tq7[]) ie2Var.o)[i6];
                        if (mu6Var == (tq7Var != null ? tq7Var.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || ((int[]) ie2Var.n)[i8] != iIdentityHashCode) {
                                i6++;
                                int i9 = ie2Var.m;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(ie2Var.m + 1);
                                        break;
                                    }
                                    if (((int[]) ie2Var.n)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    tq7 tq7Var2 = ((tq7[]) ie2Var.o)[i6];
                                    if ((tq7Var2 != null ? tq7Var2.get() : null) == mu6Var) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                tq7 tq7Var3 = ((tq7[]) ie2Var.o)[i8];
                                if ((tq7Var3 != null ? tq7Var3.get() : null) == mu6Var) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            tq7[] tq7VarArr = (tq7[]) ie2Var.o;
            int length = tq7VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                tq7[] tq7VarArr2 = new tq7[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(tq7VarArr, i10, tq7VarArr2, i12, i2 - i10);
                System.arraycopy((tq7[]) ie2Var.o, 0, tq7VarArr2, 0, i10);
                qr.L(i12, i10, i2, (int[]) ie2Var.n, iArr);
                qr.O(0, i10, 6, (int[]) ie2Var.n, iArr);
                ie2Var.o = tq7VarArr2;
                ie2Var.n = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(tq7VarArr, i10, tq7VarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) ie2Var.n;
                qr.L(i13, i10, i2, iArr2, iArr2);
            }
            ((tq7[]) ie2Var.o)[i10] = new tq7(mu6Var);
            ((int[]) ie2Var.n)[i10] = iIdentityHashCode;
            ie2Var.m++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final ou6 r(ou6 ou6Var, long j2, aq6 aq6Var) {
        ou6 ou6Var2 = null;
        while (ou6Var != null) {
            long j3 = ou6Var.a;
            if (j3 != 0 && ua3.y(j3, j2) <= 0 && !aq6Var.d(j3) && (ou6Var2 == null || ua3.y(ou6Var2.a, ou6Var.a) < 0)) {
                ou6Var2 = ou6Var;
            }
            ou6Var = ou6Var.b;
        }
        if (ou6Var2 != null) {
            return ou6Var2;
        }
        return null;
    }

    public static final ou6 s(ou6 ou6Var, mu6 mu6Var) {
        ou6 ou6VarR;
        wp6 wp6VarH = h();
        sf2 sf2VarE = wp6VarH.e();
        if (sf2VarE != null) {
            sf2VarE.invoke(mu6Var);
        }
        ou6 ou6VarR2 = r(ou6Var, wp6VarH.g(), wp6VarH.d());
        if (ou6VarR2 != null) {
            return ou6VarR2;
        }
        synchronized (c) {
            wp6 wp6VarH2 = h();
            ou6 ou6VarA = mu6Var.a();
            ou6VarA.getClass();
            ou6VarR = r(ou6VarA, wp6VarH2.g(), wp6VarH2.d());
            if (ou6VarR == null) {
                q();
                throw null;
            }
        }
        return ou6VarR;
    }

    public static final void t(int i2) {
        zi ziVar = f;
        int i3 = ((int[]) ziVar.e)[i2];
        ziVar.c(i3, ziVar.a - 1);
        ziVar.a--;
        long[] jArr = (long[]) ziVar.d;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (ua3.y(jArr[i5], j2) <= 0) {
                break;
            }
            ziVar.c(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = (long[]) ziVar.d;
        int i6 = ziVar.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < ziVar.a && ua3.y(jArr2[i7], jArr2[i8]) < 0) {
                if (ua3.y(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                ziVar.c(i7, i3);
                i3 = i7;
            } else {
                if (ua3.y(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                ziVar.c(i8, i3);
                i3 = i8;
            }
        }
        ((int[]) ziVar.e)[i2] = ziVar.c;
        ziVar.c = i2;
    }

    public static final Object u(zm2 zm2Var, sf2 sf2Var) {
        long j2 = zm2Var.b;
        Object objInvoke = sf2Var.invoke(d.b(j2));
        long j3 = e;
        e = 1 + j3;
        aq6 aq6VarB = d.b(j2);
        d = aq6VarB;
        zm2Var.b = j3;
        zm2Var.a = aq6VarB;
        zm2Var.g = 0;
        zm2Var.h = null;
        zm2Var.o();
        d = d.g(j3);
        return objInvoke;
    }

    public static final void v(wp6 wp6Var) {
        Long lValueOf;
        if (d.d(wp6Var.g())) {
            return;
        }
        long jG = wp6Var.g();
        boolean z = wp6Var.c;
        om4 om4Var = wp6Var instanceof om4 ? (om4) wp6Var : null;
        Object objValueOf = om4Var != null ? Boolean.valueOf(om4Var.m) : "read-only";
        synchronized (c) {
            zi ziVar = f;
            lValueOf = Long.valueOf(ziVar.a > 0 ? ((long[]) ziVar.d)[0] : -1L);
        }
        throw new IllegalStateException(("Snapshot is not open: snapshotId=" + jG + ", disposed=" + z + ", applied=" + objValueOf + ", lowestPin=" + lValueOf).toString());
    }

    public static final ou6 w(ou6 ou6Var, mu6 mu6Var, wp6 wp6Var) {
        ou6 ou6VarR;
        ou6 ou6VarR2;
        if (wp6Var.f()) {
            wp6Var.n(mu6Var);
        }
        long jG = wp6Var.g();
        ou6 ou6VarR3 = r(ou6Var, jG, wp6Var.d());
        if (ou6VarR3 == null) {
            synchronized (c) {
                wp6 wp6VarH = h();
                ou6 ou6VarA = mu6Var.a();
                ou6VarA.getClass();
                ou6VarR2 = r(ou6VarA, wp6VarH.g(), wp6VarH.d());
                if (ou6VarR2 == null) {
                    q();
                    throw null;
                }
            }
            ou6VarR3 = ou6VarR2;
        }
        if (ou6VarR3.a == wp6Var.g()) {
            return ou6VarR3;
        }
        synchronized (c) {
            ou6VarR = r(mu6Var.a(), jG, wp6Var.d());
            if (ou6VarR == null) {
                q();
                throw null;
            }
            if (ou6VarR.a != jG) {
                ou6 ou6VarK = k(ou6VarR, mu6Var);
                ou6VarK.a(ou6VarR);
                ou6VarK.a = wp6Var.g();
                ou6VarR = ou6VarK;
            }
        }
        wp6Var.n(mu6Var);
        return ou6VarR;
    }
}
