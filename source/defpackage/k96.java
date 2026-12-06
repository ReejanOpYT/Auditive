package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k96 {
    public final le4 a;
    public final boolean b;
    public final ki3 c;
    public final f96 d;
    public k96 e;
    public final int f;

    public k96(le4 le4Var, boolean z, ki3 ki3Var, f96 f96Var) {
        this.a = le4Var;
        this.b = z;
        this.c = ki3Var;
        this.d = f96Var;
        this.f = ki3Var.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [le4] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [le4] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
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
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final tr5 a(kt4 kt4Var) {
        ?? F;
        k96 k96VarL = l();
        if (k96VarL == null) {
            return tr5.e;
        }
        gt4 gt4Var = k96VarL.c.Q;
        if ((gt4Var.f.getAggregateChildKindSet$ui() & 8) == 0) {
            F = 0;
            break;
        }
        le4 child$ui = gt4Var.f;
        loop0: while (true) {
            if (child$ui != null) {
                if ((child$ui.getKindSet$ui() & 8) != 0) {
                    F = child$ui;
                    ?? qm4Var = 0;
                    while (F != 0) {
                        if (F instanceof i96) {
                            if (((i96) F).c()) {
                                break loop0;
                            }
                        } else if ((F.getKindSet$ui() & 8) != 0 && (F instanceof sb1)) {
                            le4 child$ui2 = ((sb1) F).m;
                            int i = 0;
                            F = F;
                            qm4Var = qm4Var;
                            while (child$ui2 != null) {
                                if ((child$ui2.getKindSet$ui() & 8) != 0) {
                                    i++;
                                    qm4Var = qm4Var;
                                    if (i == 1) {
                                        F = child$ui2;
                                    } else {
                                        if (qm4Var == 0) {
                                            qm4Var = new qm4(new le4[16]);
                                        }
                                        if (F != 0) {
                                            qm4Var.b(F);
                                            F = 0;
                                        }
                                        qm4Var.b(child$ui2);
                                    }
                                }
                                child$ui2 = child$ui2.getChild$ui();
                                F = F;
                                qm4Var = qm4Var;
                            }
                            if (i == 1) {
                            }
                        }
                        F = nb1.F(qm4Var);
                    }
                }
                if ((child$ui.getAggregateChildKindSet$ui() & 8) != 0) {
                    child$ui = child$ui.getChild$ui();
                }
            }
            F = 0;
            break;
        }
        i96 i96Var = (i96) F;
        kt4 kt4VarH = i96Var != null ? nb1.H(i96Var, 8) : null;
        return kt4VarH == null ? k96VarL.a(kt4Var) : kt4VarH.P(kt4Var, true);
    }

    public final k96 b(ky5 ky5Var, sf2 sf2Var) {
        f96 f96Var = new f96();
        f96Var.n = false;
        f96Var.o = false;
        sf2Var.invoke(f96Var);
        k96 k96Var = new k96(new j96(sf2Var), false, new ki3(this.f + (ky5Var != null ? 1000000000 : 2000000000), true), f96Var);
        k96Var.e = this;
        return k96Var;
    }

    public final void c(ki3 ki3Var, ArrayList arrayList) {
        qm4 qm4VarA = ki3Var.A();
        Object[] objArr = qm4VarA.i;
        int i = qm4VarA.n;
        for (int i2 = 0; i2 < i; i2++) {
            ki3 ki3Var2 = (ki3) objArr[i2];
            if (ki3Var2.J() && !ki3Var2.b0) {
                if (ki3Var2.Q.c(8)) {
                    arrayList.add(ec1.M(ki3Var2, this.b));
                } else {
                    c(ki3Var2, arrayList);
                }
            }
        }
    }

    public final kt4 d() {
        if (!o()) {
            i96 i96VarF = f();
            return i96VarF != null ? nb1.H(i96VarF, 8) : this.c.Q.c;
        }
        k96 k96VarL = l();
        if (k96VarL != null) {
            return k96VarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        r(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            k96 k96Var = (k96) arrayList.get(size2);
            if (k96Var.p()) {
                arrayList2.add(k96Var);
            } else if (!k96Var.d.o) {
                k96Var.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [le4] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [le4] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [qm4] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [qm4] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final i96 f() {
        ?? F;
        boolean z;
        boolean z2 = this.d.n;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        ki3 ki3Var = this.c;
        if (!z2) {
            gt4 gt4Var = ki3Var.Q;
            if ((gt4Var.f.getAggregateChildKindSet$ui() & 8) != 0) {
                loop3: for (le4 child$ui = gt4Var.f; child$ui != null; child$ui = child$ui.getChild$ui()) {
                    if ((child$ui.getKindSet$ui() & 8) != 0) {
                        F = child$ui;
                        ?? qm4Var = 0;
                        while (true) {
                            if (F != 0) {
                                if (F instanceof i96) {
                                    if (((i96) F).c()) {
                                        r4 = F;
                                    }
                                } else if ((F.getKindSet$ui() & 8) != 0 && (F instanceof sb1)) {
                                    le4 child$ui2 = ((sb1) F).m;
                                    int i = 0;
                                    F = F;
                                    qm4Var = qm4Var;
                                    while (child$ui2 != null) {
                                        if ((child$ui2.getKindSet$ui() & 8) != 0) {
                                            i++;
                                            qm4Var = qm4Var;
                                            if (i == 1) {
                                                F = child$ui2;
                                            } else {
                                                if (qm4Var == 0) {
                                                    qm4Var = new qm4(new le4[16]);
                                                }
                                                if (F != 0) {
                                                    qm4Var.b(F);
                                                    F = 0;
                                                }
                                                qm4Var.b(child$ui2);
                                            }
                                        }
                                        child$ui2 = child$ui2.getChild$ui();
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
                    if ((child$ui.getAggregateChildKindSet$ui() & 8) == 0) {
                        break;
                    }
                }
            }
        } else {
            gt4 gt4Var2 = ki3Var.Q;
            if ((gt4Var2.f.getAggregateChildKindSet$ui() & 8) != 0) {
                le4 child$ui3 = gt4Var2.f;
                F = 0;
                while (child$ui3 != null) {
                    if ((child$ui3.getKindSet$ui() & 8) != 0) {
                        le4 le4VarF = child$ui3;
                        qm4 qm4Var2 = null;
                        while (le4VarF != null) {
                            if (le4VarF instanceof i96) {
                                i96 i96Var = (i96) le4VarF;
                                ?? r0 = F;
                                if (i96Var.c()) {
                                    r0 = F;
                                    if (i96Var.g0()) {
                                        return i96Var;
                                    }
                                    if (F == 0) {
                                        r0 = i96Var;
                                    }
                                }
                                z = false;
                                F = r0;
                            } else {
                                z = true;
                                F = F;
                            }
                            if (z && (le4VarF.getKindSet$ui() & 8) != 0 && (le4VarF instanceof sb1)) {
                                int i2 = 0;
                                for (le4 child$ui4 = ((sb1) le4VarF).m; child$ui4 != null; child$ui4 = child$ui4.getChild$ui()) {
                                    if ((child$ui4.getKindSet$ui() & 8) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            le4VarF = child$ui4;
                                        } else {
                                            if (qm4Var2 == null) {
                                                qm4Var2 = new qm4(new le4[16]);
                                            }
                                            if (le4VarF != null) {
                                                qm4Var2.b(le4VarF);
                                                le4VarF = null;
                                            }
                                            qm4Var2.b(child$ui4);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            le4VarF = nb1.F(qm4Var2);
                        }
                    }
                    if ((child$ui3.getAggregateChildKindSet$ui() & 8) == 0) {
                        break;
                    }
                    child$ui3 = child$ui3.getChild$ui();
                    F = F;
                }
                r4 = F;
            }
        }
        return (i96) r4;
    }

    public final tr5 g() {
        kt4 kt4VarD = d();
        if (kt4VarD != null) {
            if (!kt4VarD.g()) {
                kt4VarD = null;
            }
            if (kt4VarD != null) {
                return y91.y(kt4VarD).P(kt4VarD, true);
            }
        }
        return tr5.e;
    }

    public final tr5 h() {
        kt4 kt4VarD = d();
        if (kt4VarD != null) {
            if (!kt4VarD.g()) {
                kt4VarD = null;
            }
            if (kt4VarD != null) {
                return y91.u(kt4VarD, true);
            }
        }
        return tr5.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.o) {
            return pt1.i;
        }
        ArrayList arrayList = new ArrayList();
        if (!p()) {
            return r(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final f96 k() {
        boolean zP = p();
        f96 f96Var = this.d;
        if (!zP) {
            return f96Var;
        }
        f96 f96VarB = f96Var.b();
        q(new ArrayList(), f96VarB);
        return f96VarB;
    }

    public final k96 l() {
        ki3 ki3VarW;
        k96 k96Var = this.e;
        if (k96Var != null) {
            return k96Var;
        }
        ki3 ki3Var = this.c;
        boolean z = this.b;
        if (!z) {
            ki3VarW = null;
            break;
        }
        ki3VarW = ki3Var.w();
        while (true) {
            if (ki3VarW == null) {
                ki3VarW = null;
                break;
            }
            f96 f96VarY = ki3VarW.y();
            if (f96VarY != null && f96VarY.n) {
                break;
            }
            ki3VarW = ki3VarW.w();
        }
        if (ki3VarW == null) {
            for (ki3 ki3VarW2 = ki3Var.w(); ki3VarW2 != null; ki3VarW2 = ki3VarW2.w()) {
                if (ki3VarW2.Q.c(8)) {
                    ki3VarW = ki3VarW2;
                }
            }
            ki3VarW = null;
        }
        if (ki3VarW == null) {
            return null;
        }
        return ec1.M(ki3VarW, z);
    }

    public final tr5 m() {
        Object objF = f();
        if (objF == null) {
            return this.c.Q.c.m1();
        }
        le4 node = ((le4) objF).getNode();
        Object objG = this.d.i.g(e96.b);
        if (objG == null) {
            objG = null;
        }
        return bc1.k(node, objG != null, true);
    }

    public final tr5 n() {
        Object objF = f();
        if (objF == null) {
            i43 i43Var = this.c.Q.c;
            return y91.y(i43Var).P(i43Var, false);
        }
        le4 node = ((le4) objF).getNode();
        Object objG = this.d.i.g(e96.b);
        if (objG == null) {
            objG = null;
        }
        return bc1.k(node, objG != null, false);
    }

    public final boolean o() {
        return this.e != null;
    }

    public final boolean p() {
        return this.b && this.d.n;
    }

    public final void q(ArrayList arrayList, f96 f96Var) {
        if (this.d.o) {
            return;
        }
        r(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            k96 k96Var = (k96) arrayList.get(size2);
            if (!k96Var.p()) {
                f96Var.f(k96Var.d);
                k96Var.q(arrayList, f96Var);
            }
        }
    }

    public final List r(ArrayList arrayList, boolean z) {
        if (o()) {
            return pt1.i;
        }
        c(this.c, arrayList);
        if (z) {
            f96 f96Var = this.d;
            jm4 jm4Var = f96Var.i;
            Object objG = jm4Var.g(p96.z);
            if (objG == null) {
                objG = null;
            }
            ky5 ky5Var = (ky5) objG;
            if (ky5Var != null && f96Var.n && !arrayList.isEmpty()) {
                arrayList.add(b(ky5Var, new ch5(ky5Var, (byte) 16)));
            }
            r96 r96Var = p96.a;
            if (jm4Var.c(r96Var) && !arrayList.isEmpty() && f96Var.n) {
                Object objG2 = jm4Var.g(r96Var);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) on0.m0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new kt(str, (byte) 24)));
                }
            }
        }
        return arrayList;
    }
}
