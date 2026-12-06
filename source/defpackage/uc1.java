package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uc1 extends nu6 implements fu6 {
    public final qf2 m;
    public final iq6 n;
    public tc1 o = new tc1(bq6.h().g());

    public uc1(qf2 qf2Var, iq6 iq6Var) {
        this.m = qf2Var;
        this.n = iq6Var;
    }

    @Override // defpackage.mu6
    public final ou6 a() {
        return this.o;
    }

    @Override // defpackage.mu6
    public final void f(ou6 ou6Var) {
        this.o = (tc1) ou6Var;
    }

    @Override // defpackage.fu6
    public final Object getValue() {
        sf2 sf2VarE = bq6.h().e();
        if (sf2VarE != null) {
            sf2VarE.invoke(this);
        }
        wp6 wp6VarH = bq6.h();
        return k((tc1) bq6.g(this.o, wp6VarH), wp6VarH, true, this.m).f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x009c A[EDGE_INSN: B:101:0x009c->B:31:0x009c BREAK  A[LOOP:1: B:16:0x0049->B:30:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0038, LOOP:1: B:16:0x0049->B:30:0x0099, LOOP_END, TryCatch #3 {all -> 0x0038, blocks: (B:8:0x0023, B:10:0x002f, B:13:0x003b, B:16:0x0049, B:18:0x0059, B:20:0x0065, B:22:0x006f, B:24:0x0087, B:26:0x008d, B:30:0x0099, B:31:0x009c), top: B:96:0x0023 }] */
    public final tc1 k(tc1 tc1Var, wp6 wp6Var, boolean z, qf2 qf2Var) {
        iq6 iq6Var;
        int i;
        tc1 tc1Var2 = tc1Var;
        if (tc1Var2.c(this, wp6Var)) {
            if (z) {
                qm4 qm4VarA = jq6.a();
                Object[] objArr = qm4VarA.i;
                int i2 = qm4VarA.n;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((ch2) objArr[i3]).b();
                }
                try {
                    xl4 xl4Var = tc1Var2.e;
                    q84 q84Var = jq6.a;
                    h83 h83Var = (h83) q84Var.w();
                    if (h83Var == null) {
                        h83Var = new h83();
                        q84Var.I(h83Var);
                    }
                    int i4 = h83Var.a;
                    Object[] objArr2 = xl4Var.b;
                    int[] iArr = xl4Var.c;
                    long[] jArr = xl4Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        mu6 mu6Var = (mu6) objArr2[i9];
                                        i = i6;
                                        h83Var.a = i4 + iArr[i9];
                                        sf2 sf2VarE = wp6Var.e();
                                        if (sf2VarE != null) {
                                            sf2VarE.invoke(mu6Var);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    h83Var.a = i4;
                } finally {
                    Object[] objArr3 = qm4VarA.i;
                    int i10 = qm4VarA.n;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((ch2) objArr3[i11]).a();
                    }
                }
            }
            return tc1Var2;
        }
        xl4 xl4Var2 = new xl4();
        q84 q84Var2 = jq6.a;
        h83 h83Var2 = (h83) q84Var2.w();
        if (h83Var2 == null) {
            h83Var2 = new h83();
            q84Var2.I(h83Var2);
        }
        int i12 = h83Var2.a;
        qm4 qm4VarA2 = jq6.a();
        Object[] objArr4 = qm4VarA2.i;
        int i13 = qm4VarA2.n;
        for (int i14 = 0; i14 < i13; i14++) {
            ((ch2) objArr4[i14]).b();
        }
        try {
            h83Var2.a = i12 + 1;
            Object objQ = ek6.q(new da(this, h83Var2, xl4Var2, i12), qf2Var);
            h83Var2.a = i12;
            Object[] objArr5 = qm4VarA2.i;
            int i15 = qm4VarA2.n;
            for (int i16 = 0; i16 < i15; i16++) {
                ((ch2) objArr5[i16]).a();
            }
            Object obj = bq6.c;
            synchronized (obj) {
                try {
                    wp6 wp6VarH = bq6.h();
                    Object obj2 = tc1Var2.f;
                    if (obj2 == tc1.h || (iq6Var = this.n) == null || !iq6Var.c(objQ, obj2)) {
                        tc1 tc1Var3 = this.o;
                        synchronized (obj) {
                            ou6 ou6VarK = bq6.k(tc1Var3, this);
                            ou6VarK.a(tc1Var3);
                            ou6VarK.a = wp6VarH.g();
                            tc1Var2 = (tc1) ou6VarK;
                            tc1Var2.e = xl4Var2;
                            tc1Var2.g = tc1Var2.d(this, wp6VarH);
                            tc1Var2.f = objQ;
                        }
                        return tc1Var2;
                    }
                    tc1Var2.e = xl4Var2;
                    tc1Var2.g = tc1Var2.d(this, wp6VarH);
                } catch (Throwable th) {
                    throw th;
                }
            }
            h83 h83Var3 = (h83) jq6.a.w();
            if (h83Var3 == null || h83Var3.a != 0) {
                return tc1Var2;
            }
            bq6.h().m();
            synchronized (obj) {
                wp6 wp6VarH2 = bq6.h();
                tc1Var2.c = wp6VarH2.g();
                tc1Var2.d = wp6VarH2.h();
                return tc1Var2;
            }
        } catch (Throwable th2) {
            Object[] objArr6 = qm4VarA2.i;
            int i17 = qm4VarA2.n;
            for (int i18 = 0; i18 < i17; i18++) {
                ((ch2) objArr6[i18]).a();
            }
            throw th2;
        }
    }

    public final tc1 l() {
        wp6 wp6VarH = bq6.h();
        return k((tc1) bq6.g(this.o, wp6VarH), wp6VarH, false, this.m);
    }

    public final String toString() {
        tc1 tc1Var = (tc1) bq6.f(this.o);
        return "DerivedState(value=" + (tc1Var.c(this, bq6.h()) ? String.valueOf(tc1Var.f) : "<Not calculated>") + ")@" + hashCode();
    }
}
