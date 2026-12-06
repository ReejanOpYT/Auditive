package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qr4 extends le4 implements uf7, jr4 {
    public jr4 i;
    public mr4 m;
    public qr4 n;
    public final String o;

    public qr4(jr4 jr4Var, mr4 mr4Var) {
        this.i = jr4Var;
        this.m = mr4Var == null ? new mr4() : mr4Var;
        this.o = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // defpackage.jr4
    public final long B(int i, long j) {
        qr4 qr4VarK0 = isAttached() ? k0() : null;
        long jB = qr4VarK0 != null ? qr4VarK0.B(i, j) : 0L;
        return pv4.e(jB, this.i.B(i, pv4.d(j, jB)));
    }

    @Override // defpackage.jr4
    public final long b0(long j, long j2, int i) {
        long jB0 = this.i.b0(j, j2, i);
        qr4 qr4VarK0 = isAttached() ? k0() : null;
        return pv4.e(jB0, qr4VarK0 != null ? qr4VarK0.b0(pv4.e(j, jB0), pv4.d(j2, jB0), i) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.jr4
    public final Object d0(long j, long j2, cy0 cy0Var) {
        or4 or4Var;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        if (cy0Var instanceof or4) {
            or4Var = (or4) cy0Var;
            int i = or4Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                or4Var.p = i - Integer.MIN_VALUE;
            } else {
                or4Var = new or4(this, (dy0) cy0Var);
            }
        } else {
            or4Var = new or4(this, (dy0) cy0Var);
        }
        or4 or4Var2 = or4Var;
        Object objD0 = or4Var2.n;
        int i2 = or4Var2.p;
        qr4 qr4VarK0 = null;
        vz0 vz0Var = vz0.i;
        if (i2 == 0) {
            mt.R(objD0);
            jr4 jr4Var = this.i;
            or4Var2.i = j;
            or4Var2.m = j2;
            or4Var2.p = 1;
            objD0 = jr4Var.d0(j, j2, or4Var2);
            if (objD0 != vz0Var) {
                j3 = j;
                j4 = j2;
            }
            return vz0Var;
        }
        if (i2 == 1) {
            j4 = or4Var2.m;
            j3 = or4Var2.i;
            mt.R(objD0);
        } else {
            if (i2 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j7 = or4Var2.i;
            mt.R(objD0);
        }
        j6 = ((in7) objD0).a;
        j5 = j7;
        return new in7(in7.e(j5, j6));
        j5 = ((in7) objD0).a;
        if (!isAttached()) {
            qr4VarK0 = this.n;
        } else if (isAttached()) {
            qr4VarK0 = k0();
        }
        if (qr4VarK0 != null) {
            long jE = in7.e(j3, j5);
            long jD = in7.d(j4, j5);
            or4Var2.i = j5;
            or4Var2.p = 2;
            objD0 = qr4VarK0.d0(jE, jD, or4Var2);
            if (objD0 != vz0Var) {
                j7 = j5;
                j6 = ((in7) objD0).a;
                j5 = j7;
            }
            return vz0Var;
        }
        j6 = 0;
        return new in7(in7.e(j5, j6));
    }

    @Override // defpackage.uf7
    public final Object h() {
        return this.o;
    }

    public final uz0 j0() {
        qr4 qr4VarK0 = k0();
        uz0 uz0VarJ0 = qr4VarK0 != null ? qr4VarK0.j0() : null;
        if (uz0VarJ0 != null && oe.E(uz0VarJ0)) {
            return uz0VarJ0;
        }
        uz0 uz0Var = this.m.d;
        if (uz0Var != null) {
            return uz0Var;
        }
        ed0.l("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final qr4 k0() {
        gt4 gt4Var;
        uf7 uf7Var = null;
        if (!isAttached()) {
            return null;
        }
        if (!getNode().isAttached()) {
            c43.b("visitAncestors called on an unattached node");
        }
        le4 parent$ui = getNode().getParent$ui();
        ki3 ki3VarJ = nb1.J(this);
        loop0: while (ki3VarJ != null) {
            if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & 262144) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                        le4 le4VarF = parent$ui;
                        qm4 qm4Var = null;
                        while (le4VarF != null) {
                            if (le4VarF instanceof uf7) {
                                uf7 uf7Var2 = (uf7) le4VarF;
                                if (ua3.m(this.o, uf7Var2.h()) && qr4.class == uf7Var2.getClass()) {
                                    uf7Var = uf7Var2;
                                    break loop0;
                                }
                            }
                            if ((le4VarF.getKindSet$ui() & 262144) != 0 && (le4VarF instanceof sb1)) {
                                int i = 0;
                                for (le4 child$ui = ((sb1) le4VarF).m; child$ui != null; child$ui = child$ui.getChild$ui()) {
                                    if ((child$ui.getKindSet$ui() & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            le4VarF = child$ui;
                                        } else {
                                            if (qm4Var == null) {
                                                qm4Var = new qm4(new le4[16]);
                                            }
                                            if (le4VarF != null) {
                                                qm4Var.b(le4VarF);
                                                le4VarF = null;
                                            }
                                            qm4Var.b(child$ui);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            le4VarF = nb1.F(qm4Var);
                        }
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            ki3VarJ = ki3VarJ.w();
            parent$ui = (ki3VarJ == null || (gt4Var = ki3VarJ.Q) == null) ? null : gt4Var.e;
        }
        return (qr4) uf7Var;
    }

    @Override // defpackage.le4
    public final void onAttach() {
        mr4 mr4Var = this.m;
        mr4Var.a = this;
        mr4Var.b = null;
        this.n = null;
        mr4Var.c = new pi3(this, (byte) 15);
        mr4Var.d = getCoroutineScope();
    }

    @Override // defpackage.le4
    public final void onDetach() {
        at5 at5Var = new at5();
        dk6.q(this, new kd(at5Var, (byte) 3));
        qr4 qr4Var = (qr4) ((uf7) at5Var.i);
        this.n = qr4Var;
        mr4 mr4Var = this.m;
        mr4Var.b = qr4Var;
        if (mr4Var.a == this) {
            mr4Var.a = null;
            mr4Var.d = null;
            mr4Var.c = u14.R;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r9 == r5) goto L27;
     */
    @Override // defpackage.jr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(long r7, defpackage.cy0 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.pr4
            if (r0 == 0) goto L13
            r0 = r9
            pr4 r0 = (defpackage.pr4) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L1a
        L13:
            pr4 r0 = new pr4
            dy0 r9 = (defpackage.dy0) r9
            r0.<init>(r6, r9)
        L1a:
            java.lang.Object r9 = r0.m
            int r1 = r0.o
            r2 = 0
            r3 = 2
            r4 = 1
            vz0 r5 = defpackage.vz0.i
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            long r6 = r0.i
            defpackage.mt.R(r9)
            goto L6e
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r6)
            return r2
        L35:
            long r7 = r0.i
            defpackage.mt.R(r9)
            goto L55
        L3b:
            defpackage.mt.R(r9)
            boolean r9 = r6.isAttached()
            if (r9 == 0) goto L48
            qr4 r2 = r6.k0()
        L48:
            if (r2 == 0) goto L5a
            r0.i = r7
            r0.o = r4
            java.lang.Object r9 = r2.u(r7, r0)
            if (r9 != r5) goto L55
            goto L6c
        L55:
            in7 r9 = (defpackage.in7) r9
            long r1 = r9.a
            goto L5c
        L5a:
            r1 = 0
        L5c:
            jr4 r6 = r6.i
            long r7 = defpackage.in7.d(r7, r1)
            r0.i = r1
            r0.o = r3
            java.lang.Object r9 = r6.u(r7, r0)
            if (r9 != r5) goto L6d
        L6c:
            return r5
        L6d:
            r6 = r1
        L6e:
            in7 r9 = (defpackage.in7) r9
            long r8 = r9.a
            long r6 = defpackage.in7.e(r6, r8)
            in7 r8 = new in7
            r8.<init>(r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr4.u(long, cy0):java.lang.Object");
    }
}
