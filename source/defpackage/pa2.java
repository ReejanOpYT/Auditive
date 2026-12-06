package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pa2 extends le4 implements ut0, iv4, oe4, mb1 {
    public final boolean i;
    public final gg2 m;
    public boolean n;
    public boolean o;
    public final int p;
    public c16 q;

    public pa2(int i, gg2 gg2Var, int i2) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        gg2Var = (i2 & 4) != 0 ? null : gg2Var;
        this.i = z;
        this.m = gg2Var;
        this.p = i;
    }

    public static boolean s0(pa2 pa2Var) {
        return pa2Var.r0(7);
    }

    @Override // defpackage.le4
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    public final boolean j0(int i) {
        int iOrdinal = ob1.E(this, i).ordinal();
        if (iOrdinal == 0) {
            return ob1.F(this);
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        ed0.b();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [le4] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [le4] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [qm4] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [qm4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void k0(ka2 ka2Var, ka2 ka2Var2) {
        gt4 gt4Var;
        gg2 gg2Var;
        ca2 ca2Var = (ca2) ((ae) nb1.K(this)).getFocusOwner();
        pa2 pa2VarG = ca2Var.g();
        if (!ka2Var.equals(ka2Var2) && (gg2Var = this.m) != null) {
            gg2Var.invoke(ka2Var, ka2Var2);
        }
        le4 node = getNode();
        if (!getNode().isAttached()) {
            c43.b("visitAncestors called on an unattached node");
        }
        le4 node2 = getNode();
        ki3 ki3VarJ = nb1.J(this);
        while (ki3VarJ != null) {
            if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & 5120) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet$ui() & 5120) != 0) {
                        if (node2 != node && (node2.getKindSet$ui() & 1024) != 0) {
                            return;
                        }
                        if ((node2.getKindSet$ui() & 4096) != 0) {
                            ?? F = node2;
                            ?? qm4Var = 0;
                            while (F != 0) {
                                if (F instanceof q92) {
                                    q92 q92Var = (q92) F;
                                    if (pa2VarG == ca2Var.g()) {
                                        q92Var.s(ka2Var2);
                                    }
                                } else if ((F.getKindSet$ui() & 4096) != 0 && (F instanceof sb1)) {
                                    le4 child$ui = ((sb1) F).m;
                                    int i = 0;
                                    F = F;
                                    qm4Var = qm4Var;
                                    while (child$ui != null) {
                                        if ((child$ui.getKindSet$ui() & 4096) != 0) {
                                            i++;
                                            qm4Var = qm4Var;
                                            if (i == 1) {
                                                F = child$ui;
                                            } else {
                                                if (qm4Var == 0) {
                                                    qm4Var = new qm4(new le4[16]);
                                                }
                                                if (F != 0) {
                                                    qm4Var.b(F);
                                                    F = 0;
                                                }
                                                qm4Var.b(child$ui);
                                            }
                                        }
                                        child$ui = child$ui.getChild$ui();
                                        F = F;
                                        qm4Var = qm4Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                F = nb1.F(qm4Var);
                            }
                        }
                    }
                    node2 = node2.getParent$ui();
                }
            }
            ki3VarJ = ki3VarJ.w();
            node2 = (ki3VarJ == null || (gt4Var = ki3VarJ.Q) == null) ? null : gt4Var.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [le4] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [le4] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [qm4] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [qm4] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final ea2 l0() {
        boolean z;
        gt4 gt4Var;
        ea2 ea2Var = new ea2();
        ea2Var.a = true;
        ga2 ga2Var = ga2.b;
        ea2Var.b = ga2Var;
        ea2Var.c = ga2Var;
        ea2Var.d = ga2Var;
        ea2Var.e = ga2Var;
        ea2Var.f = ga2Var;
        ea2Var.g = ga2Var;
        ea2Var.h = ga2Var;
        ea2Var.i = ga2Var;
        ea2Var.j = new l32((byte) 4);
        ea2Var.k = new l32((byte) 5);
        ea2Var.l = yr1.u;
        int i = this.p;
        if (i == 1) {
            z = true;
        } else if (i == 0) {
            z = !(((x63) ((z63) ((y63) f18.k(this, au0.m))).a.getValue()).a == 1);
        } else {
            if (i != 2) {
                ed0.l("Unknown Focusability");
                return null;
            }
            z = false;
        }
        ea2Var.a = z;
        le4 node = getNode();
        if (!getNode().isAttached()) {
            c43.b("visitAncestors called on an unattached node");
        }
        le4 node2 = getNode();
        ki3 ki3VarJ = nb1.J(this);
        loop0: while (ki3VarJ != null) {
            if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & 3072) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet$ui() & 3072) != 0) {
                        if (node2 != node && (node2.getKindSet$ui() & 1024) != 0) {
                            break loop0;
                        }
                        if ((node2.getKindSet$ui() & 2048) != 0) {
                            ?? qm4Var = 0;
                            ?? F = node2;
                            while (F != 0) {
                                if (F instanceof fa2) {
                                    ((fa2) F).q(ea2Var);
                                } else if ((F.getKindSet$ui() & 2048) != 0 && (F instanceof sb1)) {
                                    le4 child$ui = ((sb1) F).m;
                                    int i2 = 0;
                                    F = F;
                                    qm4Var = qm4Var;
                                    while (child$ui != null) {
                                        if ((child$ui.getKindSet$ui() & 2048) != 0) {
                                            i2++;
                                            qm4Var = qm4Var;
                                            if (i2 == 1) {
                                                F = child$ui;
                                            } else {
                                                if (qm4Var == 0) {
                                                    qm4Var = new qm4(new le4[16]);
                                                }
                                                if (F != 0) {
                                                    qm4Var.b(F);
                                                    F = 0;
                                                }
                                                qm4Var.b(child$ui);
                                            }
                                        }
                                        child$ui = child$ui.getChild$ui();
                                        F = F;
                                        qm4Var = qm4Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                F = nb1.F(qm4Var);
                            }
                        }
                    }
                    node2 = node2.getParent$ui();
                }
            }
            ki3VarJ = ki3VarJ.w();
            node2 = (ki3VarJ == null || (gt4Var = ki3VarJ.Q) == null) ? null : gt4Var.e;
        }
        return ea2Var;
    }

    public final tr5 m0(sh3 sh3Var) {
        tr5 tr5Var = l0().l;
        if (tr5Var != yr1.u) {
            return sh3Var == null ? tr5Var : tr5Var.i(sh3Var.L(nb1.I(this), 0L));
        }
        return sh3Var != null ? sh3Var.P(nb1.I(this), false) : y91.p(0L, ec1.p0(nb1.I(this).n));
    }

    public final oj3 n0() {
        gt4 gt4Var;
        Object obj;
        if (!getNode().isAttached()) {
            c43.b("visitAncestors called on an unattached node");
        }
        le4 parent$ui = getNode().getParent$ui();
        ki3 ki3VarJ = nb1.J(this);
        loop0: while (ki3VarJ != null) {
            if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & 8388640) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & 8388640) != 0) {
                        if ((8388608 & parent$ui.getKindSet$ui()) != 0) {
                            if (!(parent$ui instanceof oj3)) {
                                if (parent$ui instanceof sb1) {
                                    parent$ui = null;
                                    for (le4 child$ui = ((sb1) parent$ui).m; child$ui != null; child$ui = child$ui.getChild$ui()) {
                                        if (child$ui instanceof oj3) {
                                            parent$ui = child$ui;
                                        }
                                    }
                                } else {
                                    parent$ui = null;
                                }
                            }
                            oj3 oj3Var = (oj3) parent$ui;
                            if (oj3Var != null) {
                                return oj3Var;
                            }
                        } else if ((parent$ui.getKindSet$ui() & 32) == 0) {
                            continue;
                        } else {
                            if (parent$ui instanceof oe4) {
                                obj = parent$ui;
                            } else if (parent$ui instanceof sb1) {
                                obj = null;
                                for (le4 child$ui2 = ((sb1) parent$ui).m; child$ui2 != null; child$ui2 = child$ui2.getChild$ui()) {
                                    if (child$ui2 instanceof oe4) {
                                        obj = child$ui2;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            oe4 oe4Var = (oe4) obj;
                            if (oe4Var != null && oe4Var.J().Q(m35.b)) {
                                return (oj3) oe4Var.J().X();
                            }
                        }
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            ki3VarJ = ki3VarJ.w();
            parent$ui = (ki3VarJ == null || (gt4Var = ki3VarJ.Q) == null) ? null : gt4Var.e;
        }
        return null;
    }

    public final ka2 o0() {
        pa2 pa2VarG;
        gt4 gt4Var;
        boolean zIsAttached = isAttached();
        ka2 ka2Var = ka2.n;
        if (!zIsAttached || (pa2VarG = ((ca2) ((ae) nb1.K(this)).getFocusOwner()).g()) == null) {
            return ka2Var;
        }
        if (this == pa2VarG) {
            return ka2.i;
        }
        if (pa2VarG.isAttached()) {
            if (!pa2VarG.getNode().isAttached()) {
                c43.b("visitAncestors called on an unattached node");
            }
            le4 parent$ui = pa2VarG.getNode().getParent$ui();
            ki3 ki3VarJ = nb1.J(pa2VarG);
            while (ki3VarJ != null) {
                if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & 1024) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                            le4 le4VarF = parent$ui;
                            qm4 qm4Var = null;
                            while (le4VarF != null) {
                                if (le4VarF instanceof pa2) {
                                    if (this == ((pa2) le4VarF)) {
                                        return ka2.m;
                                    }
                                } else if ((le4VarF.getKindSet$ui() & 1024) != 0 && (le4VarF instanceof sb1)) {
                                    int i = 0;
                                    for (le4 child$ui = ((sb1) le4VarF).m; child$ui != null; child$ui = child$ui.getChild$ui()) {
                                        if ((child$ui.getKindSet$ui() & 1024) != 0) {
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
        }
        return ka2Var;
    }

    @Override // defpackage.le4
    public final void onAttach() {
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    @Override // defpackage.le4
    public final void onDetach() {
        ca2 ca2Var;
        int iOrdinal = o0().ordinal();
        if (iOrdinal == 0) {
            ca2Var = (ca2) ((ae) nb1.K(this)).getFocusOwner();
            ca2Var.c(8, true, false);
            if (this.i) {
                ca2Var.a.G();
            }
            ca2Var.d.a();
        } else if (iOrdinal == 1) {
            z92 focusOwner = ((ae) nb1.K(this)).getFocusOwner();
            pa2 pa2VarJ = ac1.j(this);
            if (pa2VarJ != null && pa2VarJ.i) {
                ca2 ca2Var2 = (ca2) focusOwner;
                ca2Var2.a.G();
                ca2Var2.d.a();
            }
        } else if (iOrdinal == 2) {
            ca2Var = (ca2) ((ae) nb1.K(this)).getFocusOwner();
            ca2Var.c(8, true, false);
            if (this.i) {
                ca2Var.a.G();
            }
            ca2Var.d.a();
        } else if (iOrdinal != 3) {
            ed0.b();
            return;
        }
        c16 c16Var = this.q;
        if (c16Var != null) {
            ((q84) c16Var).S();
        }
        this.q = null;
    }

    @Override // defpackage.iv4
    public final void onObservedReadsChanged() {
        p0();
    }

    @Override // defpackage.le4
    public final void onReset() {
        if (o0().b()) {
            ((ca2) ((ae) nb1.K(this)).getFocusOwner()).c(8, true, true);
        }
    }

    public final void p0() {
        int iOrdinal = o0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                ed0.b();
                return;
            }
        }
        at5 at5Var = new at5();
        y81.N(this, new md(at5Var, this, (byte) 26));
        Object obj = at5Var.i;
        if (obj == null) {
            ua3.s0("focusProperties");
            throw null;
        }
        if (((da2) obj).a()) {
            return;
        }
        ((ca2) ((ae) nb1.K(this)).getFocusOwner()).c(8, true, true);
    }

    public final void q0() {
    }

    public final boolean r0(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return l0().a ? j0(i) : km6.s(this, i, new od(i, (byte) 5));
        } finally {
            Trace.endSection();
        }
    }
}
