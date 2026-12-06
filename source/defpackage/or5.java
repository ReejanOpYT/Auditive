package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class or5 extends ot0 {
    public static final iu6 A = ua3.f(i65.o);
    public static final AtomicReference B = new AtomicReference(Boolean.FALSE);
    public long a;
    public final xi b;
    public final q84 c;
    public final Object d;
    public fc3 e;
    public Throwable f;
    public final ArrayList g;
    public List h;
    public km4 i;
    public final qm4 j;
    public final ArrayList k;
    public final ArrayList l;
    public final jm4 m;
    public final pb4 n;
    public final jm4 o;
    public final jm4 p;
    public ArrayList q;
    public km4 r;
    public me0 s;
    public final iu6 t;
    public boolean u;
    public final iu6 v;
    public final q84 w;
    public final hc3 x;
    public final lz0 y;
    public final h98 z;

    public or5(lz0 lz0Var) {
        xi xiVar = new xi(new kr5(this, (byte) 0));
        this.b = xiVar;
        this.c = new q84(new kr5(this, (byte) 1));
        this.d = new Object();
        this.g = new ArrayList();
        this.i = new km4();
        this.j = new qm4(new tt0[16]);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new jm4();
        this.n = new pb4((byte) 4);
        this.o = new jm4();
        this.p = new jm4();
        this.t = ua3.f(null);
        this.v = ua3.f(mr5.n);
        this.w = new q84((byte) 21);
        hc3 hc3Var = new hc3((fc3) lz0Var.T(yr1.v));
        hc3Var.W(new ch5(this, (byte) 7));
        this.x = hc3Var;
        this.y = lz0Var.R(xiVar).R(hc3Var);
        this.z = new h98((byte) 25);
    }

    public static final void G(ArrayList arrayList, or5 or5Var, tt0 tt0Var) {
        arrayList.clear();
        synchronized (or5Var.d) {
            Iterator it = or5Var.l.iterator();
            if (it.hasNext()) {
                ((jg4) it.next()).getClass();
                throw null;
            }
        }
    }

    public static void w(om4 om4Var) {
        try {
            if (om4Var.w() instanceof xp6) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            om4Var.c();
        } catch (Throwable th) {
            om4Var.c();
            throw th;
        }
    }

    public final boolean A() {
        return this.j.n != 0 || z() || B() || this.m.j();
    }

    public final boolean B() {
        return !this.u && (((ow) ((xn0) this.c.n).i).get() & 134217727) > 0;
    }

    public final boolean C() {
        boolean z;
        synchronized (this.d) {
            z = this.i.h() || this.j.n != 0 || z() || B();
        }
        return z;
    }

    public final List D() {
        List list = this.h;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.g;
        List arrayList2 = arrayList.isEmpty() ? pt1.i : new ArrayList(arrayList);
        this.h = arrayList2;
        return arrayList2;
    }

    public final void E() {
        le0 le0VarY;
        synchronized (this.d) {
            le0VarY = y();
            if (((mr5) this.v.getValue()).compareTo(mr5.m) <= 0) {
                throw ac1.a("Recomposer shutdown; frame clock awaiter will never resume", this.f);
            }
        }
        if (le0VarY != null) {
            ((me0) le0VarY).resumeWith(Unit.a);
        }
    }

    public final void F(tt0 tt0Var) {
        synchronized (this.d) {
            ArrayList arrayList = this.l;
            if (arrayList.size() > 0) {
                ((jg4) arrayList.get(0)).getClass();
                throw null;
            }
        }
    }

    public final List H(List list, km4 km4Var) {
        om4 om4VarC;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            ((jg4) obj).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            tt0 tt0Var = (tt0) entry.getKey();
            List list2 = (List) entry.getValue();
            if (tt0Var.G.F) {
                gt0.a("Check failed");
            }
            ch5 ch5Var = new ch5(tt0Var, (byte) 6);
            z95 z95Var = new z95(tt0Var, km4Var, (byte) 5);
            wp6 wp6VarH = bq6.h();
            om4 om4Var = wp6VarH instanceof om4 ? (om4) wp6VarH : null;
            if (om4Var == null || (om4VarC = om4Var.C(ch5Var, z95Var)) == null) {
                ed0.l("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                wp6 wp6VarJ = om4VarC.j();
                try {
                    synchronized (this.d) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                jg4 jg4Var = (jg4) list2.get(i2);
                                jm4 jm4Var = this.m;
                                jg4Var.getClass();
                                Object objA = dh4.a(jm4Var);
                                arrayList.add(new Pair(jg4Var, objA));
                            }
                            int size3 = arrayList.size();
                            for (int i3 = 0; i3 < size3; i3++) {
                                Pair pair = (Pair) arrayList.get(i3);
                                if (pair.m == null) {
                                    pb4 pb4Var = this.n;
                                    ((jg4) pair.i).getClass();
                                    if (((jm4) pb4Var.m).b(null)) {
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size4 = arrayList.size();
                                        for (int i4 = 0; i4 < size4; i4++) {
                                            Pair pair2 = (Pair) arrayList.get(i4);
                                            if (pair2.m == null) {
                                                pb4 pb4Var2 = this.n;
                                                ((jg4) pair2.i).getClass();
                                                jm4 jm4Var2 = (jm4) pb4Var2.m;
                                                if (jm4Var2.i()) {
                                                    ((jm4) pb4Var2.n).a();
                                                }
                                            }
                                            arrayList3.add(pair2);
                                        }
                                        arrayList = arrayList3;
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size5 = arrayList.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        if (((Pair) arrayList.get(i5)).m != null) {
                            int size6 = arrayList.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                if (((Pair) arrayList.get(i6)).m == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i7 = 0; i7 < size7; i7++) {
                                        Pair pair3 = (Pair) arrayList.get(i7);
                                        if (pair3.m == null) {
                                        }
                                    }
                                    synchronized (this.d) {
                                        tn0.W(arrayList4, this.l);
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size8 = arrayList.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        Object obj2 = arrayList.get(i8);
                                        if (((Pair) obj2).m != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    tt0Var.r(arrayList);
                    wp6.q(wp6VarJ);
                    w(om4VarC);
                } catch (Throwable th2) {
                    wp6.q(wp6VarJ);
                    throw th2;
                }
            } catch (Throwable th3) {
                w(om4VarC);
                throw th3;
            }
        }
        return on0.S0(map.keySet());
    }

    public final tt0 I(tt0 tt0Var, km4 km4Var) {
        om4 om4VarC;
        if (tt0Var.G.F || tt0Var.H == 3) {
            return null;
        }
        km4 km4Var2 = this.r;
        if (km4Var2 == null || !km4Var2.c(tt0Var)) {
            ch5 ch5Var = new ch5(tt0Var, (byte) 6);
            z95 z95Var = new z95(tt0Var, km4Var, (byte) 5);
            wp6 wp6VarH = bq6.h();
            om4 om4Var = wp6VarH instanceof om4 ? (om4) wp6VarH : null;
            if (om4Var == null || (om4VarC = om4Var.C(ch5Var, z95Var)) == null) {
                ed0.l("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    wp6 wp6VarJ = om4VarC.j();
                    if (km4Var != null) {
                        try {
                            if (km4Var.h()) {
                                cf2 cf2Var = new cf2((Object) km4Var, (Object) tt0Var, (byte) 27);
                                dh2 dh2Var = tt0Var.G;
                                if (dh2Var.F) {
                                    gt0.a("Preparing a composition while composing is not supported");
                                }
                                dh2Var.F = true;
                                try {
                                    cf2Var.b();
                                    dh2Var.F = false;
                                } catch (Throwable th) {
                                    dh2Var.F = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            wp6.q(wp6VarJ);
                            throw th2;
                        }
                    }
                    boolean zW = tt0Var.w();
                    wp6.q(wp6VarJ);
                    w(om4VarC);
                    if (zW) {
                        return tt0Var;
                    }
                } catch (Throwable th3) {
                    w(om4VarC);
                    throw th3;
                }
            }
        }
        return null;
    }

    public final void J(Throwable th, tt0 tt0Var) throws Throwable {
        if (!((Boolean) B.get()).booleanValue() || (th instanceof ns0)) {
            synchronized (this.d) {
                Log.e("ComposeInternal", "Error was captured in composition.", th);
                lr5 lr5Var = (lr5) this.t.getValue();
                if (lr5Var != null) {
                    throw lr5Var.a;
                }
                iu6 iu6Var = this.t;
                lr5 lr5Var2 = new lr5(th);
                iu6Var.getClass();
                iu6Var.j(null, lr5Var2);
            }
            throw th;
        }
        synchronized (this.d) {
            try {
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
                this.k.clear();
                this.j.h();
                this.i = new km4();
                this.l.clear();
                this.m.a();
                this.o.a();
                iu6 iu6Var2 = this.t;
                lr5 lr5Var3 = new lr5(th);
                iu6Var2.getClass();
                iu6Var2.j(null, lr5Var3);
                if (tt0Var != null) {
                    L(tt0Var);
                }
                if (y() != null) {
                    gt0.a("expected to go to inactive state due to composition error");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean K() {
        boolean zA;
        synchronized (this.d) {
            if (this.i.g()) {
                return A();
            }
            List listD = D();
            r26 r26Var = new r26(this.i);
            this.i = new km4();
            try {
                int size = listD.size();
                for (int i = 0; i < size; i++) {
                    ((tt0) listD.get(i)).x(r26Var);
                    if (((mr5) this.v.getValue()).compareTo(mr5.m) <= 0) {
                        break;
                    }
                }
                synchronized (this.d) {
                    if (y() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zA = A();
                }
                return zA;
            } catch (Throwable th) {
                synchronized (this.d) {
                    km4 km4Var = this.i;
                    int i2 = km4Var.d;
                    Iterator<E> it = r26Var.iterator();
                    while (it.hasNext()) {
                        km4Var.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void L(tt0 tt0Var) {
        ArrayList arrayList = this.q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.q = arrayList;
        }
        if (!arrayList.contains(tt0Var)) {
            arrayList.add(tt0Var);
        }
        if (this.g.remove(tt0Var)) {
            this.h = null;
        }
    }

    @Override // defpackage.ot0
    public final void a(tt0 tt0Var, gg2 gg2Var) throws Throwable {
        mr5 mr5Var;
        boolean zContains;
        om4 om4VarC;
        boolean z = tt0Var.G.F;
        synchronized (this.d) {
            mr5 mr5Var2 = (mr5) this.v.getValue();
            mr5Var = mr5.m;
            zContains = mr5Var2.compareTo(mr5Var) > 0 ? true ^ D().contains(tt0Var) : true;
        }
        try {
            ch5 ch5Var = new ch5(tt0Var, (byte) 6);
            z95 z95Var = new z95(tt0Var, null, (byte) 5);
            wp6 wp6VarH = bq6.h();
            om4 om4Var = wp6VarH instanceof om4 ? (om4) wp6VarH : null;
            if (om4Var == null || (om4VarC = om4Var.C(ch5Var, z95Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                wp6 wp6VarJ = om4VarC.j();
                try {
                    tt0Var.k(gg2Var);
                    wp6.q(wp6VarJ);
                    w(om4VarC);
                    synchronized (this.d) {
                        if (((mr5) this.v.getValue()).compareTo(mr5Var) > 0 && !D().contains(tt0Var)) {
                            this.g.add(tt0Var);
                            this.h = null;
                        }
                    }
                    if (!z) {
                        bq6.h().m();
                    }
                    try {
                        F(tt0Var);
                        try {
                            tt0Var.e();
                            tt0Var.g();
                            if (z) {
                                return;
                            }
                            bq6.h().m();
                        } catch (Throwable th) {
                            J(th, null);
                        }
                    } catch (Throwable th2) {
                        J(th2, tt0Var);
                    }
                } catch (Throwable th3) {
                    wp6.q(wp6VarJ);
                    throw th3;
                }
            } catch (Throwable th4) {
                w(om4VarC);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.d) {
                }
            }
            J(th5, tt0Var);
        }
    }

    @Override // defpackage.ot0
    public final km4 b(tt0 tt0Var, hl6 hl6Var, gg2 gg2Var) {
        q84 q84Var = this.w;
        try {
            hl6 hl6Var2 = tt0Var.A;
            tt0Var.A = hl6Var;
            try {
                a(tt0Var, gg2Var);
                km4 km4Var = (km4) q84Var.w();
                if (km4Var == null) {
                    km4Var = q26.a;
                    km4Var.getClass();
                }
                tt0Var.A = hl6Var2;
                q84Var.I(null);
                return km4Var;
            } catch (Throwable th) {
                tt0Var.A = hl6Var2;
                throw th;
            }
        } catch (Throwable th2) {
            q84Var.I(null);
            throw th2;
        }
    }

    @Override // defpackage.ot0
    public final lz0 j() {
        return this.y;
    }

    @Override // defpackage.ot0
    public final void l(tt0 tt0Var) {
        le0 le0VarY;
        synchronized (this.d) {
            if (this.j.i(tt0Var)) {
                le0VarY = null;
            } else {
                this.j.b(tt0Var);
                le0VarY = y();
            }
        }
        if (le0VarY != null) {
            ((me0) le0VarY).resumeWith(Unit.a);
        }
    }

    @Override // defpackage.ot0
    public final ig4 m(jg4 jg4Var) {
        ig4 ig4Var;
        synchronized (this.d) {
            ig4Var = (ig4) this.o.k(jg4Var);
        }
        return ig4Var;
    }

    @Override // defpackage.ot0
    public final km4 n(tt0 tt0Var, hl6 hl6Var, km4 km4Var) {
        q84 q84Var = this.w;
        try {
            K();
            tt0Var.x(new r26(km4Var));
            hl6 hl6Var2 = tt0Var.A;
            tt0Var.A = hl6Var;
            try {
                tt0 tt0VarI = I(tt0Var, null);
                if (tt0VarI != null) {
                    F(tt0Var);
                    tt0VarI.e();
                    tt0VarI.g();
                }
                km4 km4Var2 = (km4) q84Var.w();
                if (km4Var2 == null) {
                    km4Var2 = q26.a;
                    km4Var2.getClass();
                }
                tt0Var.A = hl6Var2;
                q84Var.I(null);
                return km4Var2;
            } catch (Throwable th) {
                tt0Var.A = hl6Var2;
                throw th;
            }
        } catch (Throwable th2) {
            q84Var.I(null);
            throw th2;
        }
    }

    @Override // defpackage.ot0
    public final void q(jr5 jr5Var) {
        q84 q84Var = this.w;
        km4 km4Var = (km4) q84Var.w();
        if (km4Var == null) {
            km4 km4Var2 = q26.a;
            km4Var = new km4();
            q84Var.I(km4Var);
        }
        km4Var.a(jr5Var);
    }

    @Override // defpackage.ot0
    public final void r(tt0 tt0Var) {
        synchronized (this.d) {
            try {
                km4 km4Var = this.r;
                if (km4Var == null) {
                    km4 km4Var2 = q26.a;
                    km4Var = new km4();
                    this.r = km4Var;
                }
                km4Var.a(tt0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ot0
    public final ne0 s(pi3 pi3Var) {
        q84 q84Var = this.c;
        xn0 xn0Var = (xn0) q84Var.n;
        at4 at4Var = new at4();
        at4Var.a = pi3Var;
        return xn0Var.h(at4Var, (cf2) q84Var.o);
    }

    @Override // defpackage.ot0
    public final void v(tt0 tt0Var) {
        synchronized (this.d) {
            if (this.g.remove(tt0Var)) {
                this.h = null;
            }
            this.j.k(tt0Var);
            this.k.remove(tt0Var);
        }
    }

    public final void x() {
        synchronized (this.d) {
            if (((mr5) this.v.getValue()).compareTo(mr5.p) >= 0) {
                iu6 iu6Var = this.v;
                mr5 mr5Var = mr5.m;
                iu6Var.getClass();
                iu6Var.j(null, mr5Var);
            }
        }
        this.x.e(null);
    }

    public final le0 y() {
        iu6 iu6Var = this.v;
        int iCompareTo = ((mr5) iu6Var.getValue()).compareTo(mr5.m);
        iu6 iu6Var2 = this.t;
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.k;
        qm4 qm4Var = this.j;
        if (iCompareTo > 0) {
            Object value = iu6Var2.getValue();
            mr5 mr5Var = mr5.q;
            mr5 mr5Var2 = mr5.n;
            if (value == null) {
                if (this.e == null) {
                    this.i = new km4();
                    qm4Var.h();
                    if (z() || B()) {
                        mr5Var2 = mr5.o;
                    }
                } else {
                    mr5Var2 = (qm4Var.n != 0 || this.i.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || z() || B() || this.m.j()) ? mr5Var : mr5.p;
                }
            }
            iu6Var.getClass();
            iu6Var.j(null, mr5Var2);
            if (mr5Var2 != mr5Var) {
                return null;
            }
            me0 me0Var = this.s;
            this.s = null;
            return me0Var;
        }
        List listD = D();
        int size = listD.size();
        for (int i = 0; i < size; i++) {
        }
        this.g.clear();
        this.h = pt1.i;
        this.i = new km4();
        qm4Var.h();
        arrayList2.clear();
        arrayList.clear();
        this.q = null;
        me0 me0Var2 = this.s;
        if (me0Var2 != null) {
            me0Var2.a(null);
        }
        this.s = null;
        iu6Var2.setValue(null);
        return null;
    }

    public final boolean z() {
        return !this.u && (((ow) ((xn0) this.b.n).i).get() & 134217727) > 0;
    }
}
