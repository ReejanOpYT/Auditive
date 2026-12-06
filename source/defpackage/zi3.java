package defpackage;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zi3 implements ks0 {
    public final String A;
    public final ki3 i;
    public ot0 m;
    public uw6 n;
    public int o;
    public int p;
    public final jm4 q;
    public final jm4 r;
    public final ti3 s;
    public final qi3 t;
    public final jm4 u;
    public final tw6 v;
    public final jm4 w;
    public final qm4 x;
    public int y;
    public int z;

    public zi3(ki3 ki3Var, uw6 uw6Var) {
        this.i = ki3Var;
        this.n = uw6Var;
        long[] jArr = p26.a;
        this.q = new jm4();
        this.r = new jm4();
        this.s = new ti3(this);
        this.t = new qi3(this);
        this.u = new jm4();
        this.v = new tw6();
        this.w = new jm4();
        this.x = new qm4(new Object[16]);
        this.A = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void c(ri3 ri3Var) {
        km4 km4Var;
        m55 m55Var = ri3Var.f;
        if (m55Var != null) {
            m55Var.h.set(o55.m);
            lu5 lu5Var = m55Var.k;
            if (((km4) lu5Var.g).h()) {
                km4Var = (km4) lu5Var.g;
                km4 km4Var2 = q26.a;
                lu5Var.g = new km4();
                ((qm4) lu5Var.c).h();
            } else {
                km4Var = null;
            }
            lu5Var.c();
            tt0 tt0Var = m55Var.a;
            tt0Var.B = null;
            if (km4Var != null) {
                tt0Var.F.i = km4Var;
                tt0Var.H = (byte) 2;
            }
            ri3Var.f = null;
            tt0 tt0Var2 = ri3Var.c;
            if (tt0Var2 != null) {
                tt0Var2.a();
            }
            ri3Var.c = null;
        }
    }

    public final void a(ri3 ri3Var, boolean z) {
        m55 m55Var = ri3Var.f;
        if (m55Var != null) {
            wp6 wp6VarK = ek6.k();
            sf2 sf2VarE = wp6VarK != null ? wp6VarK.e() : null;
            wp6 wp6VarP = ek6.p(wp6VarK);
            try {
                ki3 ki3Var = this.i;
                ki3Var.B = true;
                if (z) {
                    while (!m55Var.c()) {
                        try {
                            m55Var.e(new gc2((byte) 15));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                m55Var.a();
                ri3Var.f = null;
                ki3Var.B = false;
                ek6.t(wp6VarK, wp6VarP, sf2VarE);
            } catch (Throwable th2) {
                ek6.t(wp6VarK, wp6VarP, sf2VarE);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // defpackage.ks0
    public final void b() {
        tt0 tt0Var;
        ki3 ki3Var = this.i;
        ki3Var.B = true;
        jm4 jm4Var = this.q;
        Object[] objArr = jm4Var.c;
        long[] jArr = jm4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (tt0Var = ((ri3) objArr[(i << 3) + i3]).c) != null) {
                            tt0Var.a();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        ki3Var.R();
        ki3Var.B = false;
        jm4Var.a();
        this.r.a();
        this.z = 0;
        this.y = 0;
        this.u.a();
        h();
    }

    @Override // defpackage.ks0
    public final void d() {
        j(true);
    }

    public final qw6 e(Object obj) {
        return !this.i.J() ? new wi3() : new xi3(this, obj);
    }

    public final void f(int i) {
        boolean z;
        boolean z2 = false;
        this.y = 0;
        List listQ = this.i.q();
        zl4 zl4Var = (zl4) listQ;
        int i2 = (((qm4) zl4Var.m).n - this.z) - 1;
        if (i <= i2) {
            this.v.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objG = this.q.g((ki3) zl4Var.get(i3));
                    objG.getClass();
                    ((cm4) this.v.m).a(((ri3) objG).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.n.b(this.v);
            wp6 wp6VarK = ek6.k();
            sf2 sf2VarE = wp6VarK != null ? wp6VarK.e() : null;
            wp6 wp6VarP = ek6.p(wp6VarK);
            z = false;
            while (i2 >= i) {
                try {
                    ki3 ki3Var = (ki3) ((zl4) listQ).get(i2);
                    Object objG2 = this.q.g(ki3Var);
                    objG2.getClass();
                    ri3 ri3Var = (ri3) objG2;
                    Object obj = ri3Var.a;
                    if (((cm4) this.v.m).c(obj)) {
                        this.y++;
                        if (((Boolean) ri3Var.g.getValue()).booleanValue()) {
                            oi3 oi3Var = ki3Var.R;
                            c24 c24Var = oi3Var.p;
                            ii3 ii3Var = ii3.n;
                            c24Var.w = ii3Var;
                            tu3 tu3Var = oi3Var.q;
                            if (tu3Var != null) {
                                tu3Var.u = ii3Var;
                            }
                            m(ri3Var, false);
                            if (ri3Var.h) {
                                z = true;
                            }
                        }
                    } else {
                        ki3 ki3Var2 = this.i;
                        ki3Var2.B = true;
                        this.q.k(ki3Var);
                        tt0 tt0Var = ri3Var.c;
                        if (tt0Var != null) {
                            tt0Var.a();
                        }
                        this.i.S(i2, 1);
                        ki3Var2.B = false;
                    }
                    this.r.k(obj);
                    i2--;
                } catch (Throwable th) {
                    ek6.t(wp6VarK, wp6VarP, sf2VarE);
                    throw th;
                }
            }
            ek6.t(wp6VarK, wp6VarP, sf2VarE);
        } else {
            z = false;
        }
        if (z) {
            synchronized (bq6.c) {
                km4 km4Var = bq6.j.h;
                if (km4Var != null && km4Var.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                bq6.c();
            }
        }
        h();
    }

    public final void g(Object obj) {
        h();
        ki3 ki3Var = (ki3) this.u.k(obj);
        ki3 ki3Var2 = this.i;
        if (ki3Var != null) {
            if (this.z <= 0) {
                c43.b("No pre-composed items to dispose");
            }
            int iJ = ((qm4) ((zl4) ki3Var2.q()).m).j(ki3Var);
            if (iJ < ((qm4) ((zl4) ki3Var2.q()).m).n - this.z) {
                c43.b("Item is not in pre-composed item range");
            }
            this.y++;
            this.z--;
            ri3 ri3Var = (ri3) this.q.g(ki3Var);
            if (ri3Var != null) {
                c(ri3Var);
            }
            int i = (((qm4) ((zl4) ki3Var2.q()).m).n - this.z) - this.y;
            k(iJ, i);
            f(i);
        }
        if (this.x.i(obj)) {
            ki3.X(ki3Var2, true, 6);
        }
    }

    public final void h() {
        int i = ((qm4) ((zl4) this.i.q()).m).n;
        int i2 = this.q.e;
        if (i2 != i) {
            c43.a("Inconsistency between the count of nodes tracked by the state (" + i2 + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        int i3 = this.y;
        int i4 = this.z;
        if ((i - i3) - i4 < 0) {
            StringBuilder sbR = g21.r(i, i3, "Incorrect state. Total children ", ". Reusable children ", ". Precomposed children ");
            sbR.append(i4);
            c43.a(sbR.toString());
        }
        int i5 = this.u.e;
        int i6 = this.z;
        if (i5 == i6) {
            return;
        }
        c43.a("Incorrect state. Precomposed children " + i6 + ". Map size " + i5);
    }

    @Override // defpackage.ks0
    public final void i() {
        j(false);
    }

    public final void j(boolean z) {
        this.z = 0;
        this.u.a();
        List listQ = this.i.q();
        int i = ((qm4) ((zl4) listQ).m).n;
        if (this.y != i) {
            this.y = i;
            wp6 wp6VarK = ek6.k();
            sf2 sf2VarE = wp6VarK != null ? wp6VarK.e() : null;
            wp6 wp6VarP = ek6.p(wp6VarK);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    ki3 ki3Var = (ki3) ((zl4) listQ).get(i2);
                    ri3 ri3Var = (ri3) this.q.g(ki3Var);
                    if (ri3Var != null && ((Boolean) ri3Var.g.getValue()).booleanValue()) {
                        oi3 oi3Var = ki3Var.R;
                        c24 c24Var = oi3Var.p;
                        ii3 ii3Var = ii3.n;
                        c24Var.w = ii3Var;
                        tu3 tu3Var = oi3Var.q;
                        if (tu3Var != null) {
                            tu3Var.u = ii3Var;
                        }
                        m(ri3Var, z);
                        ri3Var.a = fu4.u0;
                    }
                } catch (Throwable th) {
                    ek6.t(wp6VarK, wp6VarP, sf2VarE);
                    throw th;
                }
            }
            ek6.t(wp6VarK, wp6VarP, sf2VarE);
            this.r.a();
        }
        h();
    }

    public final void k(int i, int i2) {
        ki3 ki3Var = this.i;
        ki3Var.B = true;
        ki3Var.N(i, i2, 1);
        ki3Var.B = false;
    }

    public final void l(Object obj, gg2 gg2Var, boolean z) {
        ki3 ki3Var = this.i;
        if (ki3Var.J()) {
            h();
            if (this.r.c(obj)) {
                return;
            }
            this.w.k(obj);
            jm4 jm4Var = this.u;
            Object objG = jm4Var.g(obj);
            if (objG == null) {
                objG = o(obj);
                if (objG != null) {
                    k(((qm4) ((zl4) ki3Var.q()).m).j(objG), ((qm4) ((zl4) ki3Var.q()).m).n);
                    this.z++;
                } else {
                    int i = ((qm4) ((zl4) ki3Var.q()).m).n;
                    ki3 ki3Var2 = new ki3(2);
                    ki3Var.B = true;
                    ki3Var.D(i, ki3Var2);
                    ki3Var.B = false;
                    this.z++;
                    objG = ki3Var2;
                }
                jm4Var.m(obj, objG);
            }
            n((ki3) objG, obj, z, gg2Var);
        }
    }

    public final void m(ri3 ri3Var, boolean z) {
        tt0 tt0Var;
        if (z || !ri3Var.h) {
            ri3Var.g = jm6.k(Boolean.FALSE);
        } else {
            ri3Var.g.setValue(Boolean.FALSE);
        }
        if (ri3Var.f != null) {
            c(ri3Var);
            return;
        }
        if (z) {
            tt0 tt0Var2 = ri3Var.c;
            if (tt0Var2 != null) {
                tt0Var2.m();
                return;
            }
            return;
        }
        sz4 sz4VarM8getOutOfFrameExecutor = ((ae) ni3.a(this.i)).m8getOutOfFrameExecutor();
        if (sz4VarM8getOutOfFrameExecutor != null) {
            ((ae) sz4VarM8getOutOfFrameExecutor).H(new pi3(ri3Var, (byte) 0));
        } else {
            if (ri3Var.h || (tt0Var = ri3Var.c) == null) {
                return;
            }
            tt0Var.m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d4, B:66:0x00d8, B:78:0x011c, B:67:0x00e5, B:68:0x00f0, B:70:0x00f4, B:72:0x0109, B:76:0x0113, B:75:0x010e, B:77:0x0119, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:81:0x0126, B:82:0x0130), top: B:85:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d4, B:66:0x00d8, B:78:0x011c, B:67:0x00e5, B:68:0x00f0, B:70:0x00f4, B:72:0x0109, B:76:0x0113, B:75:0x010e, B:77:0x0119, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:81:0x0126, B:82:0x0130), top: B:85:0x0076 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n(ki3 ki3Var, Object obj, boolean z, gg2 gg2Var) {
        boolean z2;
        tt0 tt0Var;
        jm4 jm4Var = this.q;
        Object objG = jm4Var.g(ki3Var);
        Object obj2 = objG;
        if (objG == null) {
            yq0 yq0Var = oe.i;
            ri3 ri3Var = new ri3();
            ri3Var.a = obj;
            ri3Var.b = yq0Var;
            ri3Var.c = null;
            ri3Var.g = jm6.k(Boolean.TRUE);
            jm4Var.m(ki3Var, ri3Var);
            obj2 = ri3Var;
        }
        ri3 ri3Var2 = (ri3) obj2;
        boolean z3 = ri3Var2.b != gg2Var;
        if (ri3Var2.f != null) {
            if (z3) {
                c(ri3Var2);
            } else if (z) {
                return;
            } else {
                a(ri3Var2, true);
            }
        }
        tt0 tt0Var2 = ri3Var2.c;
        if (tt0Var2 != null) {
            synchronized (tt0Var2.o) {
                z2 = tt0Var2.y.e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || ri3Var2.d) {
            ri3Var2.b = gg2Var;
            if (ri3Var2.f != null) {
                c43.a("new subcompose call while paused composition is still active");
            }
            wp6 wp6VarK = ek6.k();
            sf2 sf2VarE = wp6VarK != null ? wp6VarK.e() : null;
            wp6 wp6VarP = ek6.p(wp6VarK);
            try {
                ki3 ki3Var2 = this.i;
                ki3Var2.B = true;
                tt0 tt0Var3 = ri3Var2.c;
                ot0 ot0Var = this.m;
                if (ot0Var == null) {
                    c43.c("parent composition reference not set");
                    throw new dq0();
                }
                if (tt0Var3 == null) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = kv7.a;
                        tt0Var = new tt0(ot0Var, new ri7(ki3Var));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = kv7.a;
                        tt0Var = new tt0(ot0Var, new ri7(ki3Var));
                    }
                    tt0Var3 = tt0Var;
                } else {
                    if (tt0Var3.H == 3) {
                        if (z) {
                            ViewGroup.LayoutParams layoutParams3 = kv7.a;
                            tt0Var = new tt0(ot0Var, new ri7(ki3Var));
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = kv7.a;
                            tt0Var = new tt0(ot0Var, new ri7(ki3Var));
                        }
                        tt0Var3 = tt0Var;
                    }
                }
                ri3Var2.c = tt0Var3;
                gg2 yq0Var2 = ri3Var2.b;
                if (((ae) ni3.a(this.i)).m8getOutOfFrameExecutor() != null) {
                    ri3Var2.h = false;
                } else {
                    ri3Var2.h = true;
                    yq0Var2 = new yq0(1524156494, true, new ij2(ri3Var2, yq0Var2, (byte) 6));
                }
                if (z) {
                    if (ri3Var2.e) {
                        tt0Var3.j();
                        tt0Var3.q();
                        ri3Var2.f = tt0Var3.l(true, yq0Var2);
                    } else {
                        ri3Var2.f = tt0Var3.l(tt0Var3.j(), yq0Var2);
                    }
                } else if (ri3Var2.e) {
                    tt0Var3.j();
                    tt0Var3.q();
                    dh2 dh2Var = tt0Var3.G;
                    dh2Var.z = 0;
                    dh2Var.y = true;
                    tt0Var3.i.a(tt0Var3, yq0Var2);
                    if (dh2Var.F || dh2Var.z != 0) {
                        ui5.a("Cannot disable reuse from root if it was caused by other groups");
                    }
                    dh2Var.z = -1;
                    dh2Var.y = false;
                } else {
                    tt0Var3.A(yq0Var2);
                }
                ri3Var2.e = false;
                ki3Var2.B = false;
                ek6.t(wp6VarK, wp6VarP, sf2VarE);
                ri3Var2.d = false;
            } catch (Throwable th) {
                ek6.t(wp6VarK, wp6VarP, sf2VarE);
                throw th;
            }
        }
    }

    public final ki3 o(Object obj) {
        jm4 jm4Var;
        int i;
        if (this.y == 0) {
            return null;
        }
        zl4 zl4Var = (zl4) this.i.q();
        int i2 = ((qm4) zl4Var.m).n - this.z;
        int i3 = i2 - this.y;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            jm4Var = this.q;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objG = jm4Var.g((ki3) zl4Var.get(i5));
            objG.getClass();
            if (ua3.m(((ri3) objG).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object objG2 = jm4Var.g((ki3) zl4Var.get(i4));
                objG2.getClass();
                ri3 ri3Var = (ri3) objG2;
                Object obj2 = ri3Var.a;
                if (obj2 == fu4.u0 || this.n.d(obj, obj2)) {
                    ri3Var.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            k(i5, i3);
        }
        this.y--;
        ki3 ki3Var = (ki3) zl4Var.get(i3);
        Object objG3 = jm4Var.g(ki3Var);
        objG3.getClass();
        ri3 ri3Var2 = (ri3) objG3;
        ri3Var2.g = jm6.k(Boolean.TRUE);
        ri3Var2.e = true;
        ri3Var2.d = true;
        return ki3Var;
    }
}
