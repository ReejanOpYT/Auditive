package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rc3 implements fc3 {
    public static final /* synthetic */ long i;
    public static final /* synthetic */ long m;
    public static final /* synthetic */ int n = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ur.a;
        m = unsafe.objectFieldOffset(rc3.class.getDeclaredField("_state$volatile"));
        i = unsafe.objectFieldOffset(rc3.class.getDeclaredField("_parentHandle$volatile"));
    }

    public rc3(boolean z) {
        this._state$volatile = z ? e58.G : e58.F;
    }

    public static oj0 g0(ts3 ts3Var) {
        while (ts3Var.k()) {
            ts3Var = ts3Var.j();
        }
        while (true) {
            ts3Var = ts3Var.i();
            if (!ts3Var.k()) {
                if (ts3Var instanceof oj0) {
                    return (oj0) ts3Var;
                }
                if (ts3Var instanceof mt4) {
                    return null;
                }
            }
        }
    }

    public static String o0(Object obj) {
        if (!(obj instanceof mc3)) {
            if (obj instanceof t23) {
                return ((t23) obj).c() ? "Active" : "New";
            }
            return obj instanceof cq0 ? "Cancelled" : "Completed";
        }
        mc3 mc3Var = (mc3) obj;
        if (mc3Var.e()) {
            return "Cancelling";
        }
        return mc3Var.f() ? "Completing" : "Active";
    }

    @Override // defpackage.lz0
    public final Object C(Object obj, gg2 gg2Var) {
        return gg2Var.invoke(obj, this);
    }

    public String D() {
        return "Job was cancelled";
    }

    @Override // defpackage.lz0
    public final lz0 E(kz0 kz0Var) {
        return kh7.D(this, kz0Var);
    }

    public boolean G(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return v(th) && O();
    }

    public final void H(t23 t23Var, Object obj) {
        Unsafe unsafe = ur.a;
        long j = i;
        nj0 nj0Var = (nj0) unsafe.getObjectVolatile(this, j);
        if (nj0Var != null) {
            nj0Var.a();
            unsafe.putObjectVolatile(this, j, rt4.i);
        }
        dq0 dq0Var = null;
        cq0 cq0Var = obj instanceof cq0 ? (cq0) obj : null;
        Throwable th = cq0Var != null ? cq0Var.a : null;
        if (t23Var instanceof jc3) {
            try {
                ((jc3) t23Var).n(th);
                return;
            } catch (Throwable th2) {
                Y(new dq0("Exception in completion handler " + t23Var + " for " + this, th2));
                return;
            }
        }
        mt4 mt4VarB = t23Var.b();
        if (mt4VarB != null) {
            mt4VarB.d(new hp3(1), 1);
            Object objH = mt4VarB.h();
            objH.getClass();
            for (ts3 ts3VarI = (ts3) objH; !ts3VarI.equals(mt4VarB); ts3VarI = ts3VarI.i()) {
                if (ts3VarI instanceof jc3) {
                    try {
                        ((jc3) ts3VarI).n(th);
                    } catch (Throwable th3) {
                        if (dq0Var != null) {
                            bc1.f(dq0Var, th3);
                        } else {
                            dq0Var = new dq0("Exception in completion handler " + ts3VarI + " for " + this, th3);
                        }
                    }
                }
            }
            if (dq0Var != null) {
                Y(dq0Var);
            }
        }
    }

    public final Throwable I(Object obj) {
        Throwable thD;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new gc3(D(), null, this) : th;
        }
        obj.getClass();
        rc3 rc3Var = (rc3) obj;
        Object objU = rc3Var.U();
        if (objU instanceof mc3) {
            thD = ((mc3) objU).d();
        } else if (objU instanceof cq0) {
            thD = ((cq0) objU).a;
        } else {
            if (objU instanceof t23) {
                lo0.m(objU, "Cannot be cancelling child in this state: ");
                return null;
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new gc3("Parent job is ".concat(o0(objU)), thD, rc3Var) : cancellationException;
    }

    public final Object J(mc3 mc3Var, Object obj) throws Throwable {
        Throwable th;
        rc3 rc3Var;
        mc3 mc3Var2;
        cq0 cq0Var = obj instanceof cq0 ? (cq0) obj : null;
        Throwable th2 = cq0Var != null ? cq0Var.a : null;
        synchronized (mc3Var) {
            try {
                boolean zE = mc3Var.e();
                ArrayList<Throwable> arrayListG = mc3Var.g(th2);
                Throwable thN = N(mc3Var, arrayListG);
                if (thN != null) {
                    try {
                        if (arrayListG.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                            for (Throwable th3 : arrayListG) {
                                if (th3 != thN && th3 != thN && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    bc1.f(thN, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thN != null && thN != th2) {
                    obj = new cq0(thN, false);
                }
                if (thN != null && (z(thN) || X(thN))) {
                    obj.getClass();
                    ur.a.compareAndSwapInt((cq0) obj, cq0.b, 0, 1);
                }
                if (!zE) {
                    i0(thN);
                }
                j0(obj);
                Object u23Var = obj instanceof t23 ? new u23((t23) obj) : obj;
                while (true) {
                    Unsafe unsafe = ur.a;
                    long j = m;
                    rc3Var = this;
                    mc3Var2 = mc3Var;
                    if (unsafe.compareAndSwapObject(rc3Var, j, mc3Var2, u23Var) || unsafe.getObjectVolatile(rc3Var, j) != mc3Var2) {
                        break;
                    }
                    this = rc3Var;
                    mc3Var = mc3Var2;
                }
                rc3Var.H(mc3Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final fa6 K() {
        return new sr(new oc3(null, this), (byte) 3);
    }

    public final Object L() throws Throwable {
        Object objU = U();
        if (objU instanceof t23) {
            ed0.l("This job has not completed yet");
            return null;
        }
        if (objU instanceof cq0) {
            throw ((cq0) objU).a;
        }
        return e58.D(objU);
    }

    public final Throwable N(mc3 mc3Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (mc3Var.e()) {
                return new gc3(D(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof z97) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof z97)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean O() {
        return true;
    }

    public boolean P() {
        return this instanceof vp0;
    }

    public final mt4 Q(t23 t23Var) {
        mt4 mt4VarB = t23Var.b();
        if (mt4VarB != null) {
            return mt4VarB;
        }
        if (t23Var instanceof it1) {
            return new mt4();
        }
        if (t23Var instanceof jc3) {
            m0((jc3) t23Var);
            return null;
        }
        lo0.m(t23Var, "State should have list: ");
        return null;
    }

    @Override // defpackage.lz0
    public final lz0 R(lz0 lz0Var) {
        return kh7.G(this, lz0Var);
    }

    @Override // defpackage.lz0
    public final jz0 T(kz0 kz0Var) {
        return kh7.t(this, kz0Var);
    }

    public final Object U() {
        return ur.a.getObjectVolatile(this, m);
    }

    @Override // defpackage.fc3
    public final boolean V() {
        return !(U() instanceof t23);
    }

    @Override // defpackage.fc3
    public final fh1 W(sf2 sf2Var) {
        return a0(true, new pb3(sf2Var));
    }

    public boolean X(Throwable th) {
        return false;
    }

    public void Y(dq0 dq0Var) {
        throw dq0Var;
    }

    public final void Z(fc3 fc3Var) {
        long j = i;
        rt4 rt4Var = rt4.i;
        if (fc3Var == null) {
            ur.a.putObjectVolatile(this, j, rt4Var);
            return;
        }
        fc3Var.start();
        nj0 nj0VarR = fc3Var.r(this);
        Unsafe unsafe = ur.a;
        unsafe.putObjectVolatile(this, j, nj0VarR);
        if (V()) {
            nj0VarR.a();
            unsafe.putObjectVolatile(this, j, rt4Var);
        }
    }

    public final fh1 a0(boolean z, jc3 jc3Var) {
        rc3 rc3Var;
        jc3 jc3Var2;
        boolean zD;
        jc3Var.o = this;
        loop0: while (true) {
            Object objU = this.U();
            if (!(objU instanceof it1)) {
                rc3Var = this;
                jc3Var2 = jc3Var;
                boolean z2 = objU instanceof t23;
                rt4 rt4Var = rt4.i;
                if (z2) {
                    t23 t23Var = (t23) objU;
                    mt4 mt4VarB = t23Var.b();
                    if (mt4VarB == null) {
                        rc3Var.m0((jc3) objU);
                    } else {
                        if (jc3Var2.m()) {
                            mc3 mc3Var = t23Var instanceof mc3 ? (mc3) t23Var : null;
                            Throwable thD = mc3Var != null ? mc3Var.d() : null;
                            if (thD == null) {
                                zD = mt4VarB.d(jc3Var2, 5);
                            } else if (z) {
                                jc3Var2.n(thD);
                                return rt4Var;
                            }
                        } else {
                            zD = mt4VarB.d(jc3Var2, 1);
                        }
                        if (zD) {
                            break;
                        }
                    }
                    this = rc3Var;
                    jc3Var = jc3Var2;
                } else if (z) {
                    Object objU2 = rc3Var.U();
                    cq0 cq0Var = objU2 instanceof cq0 ? (cq0) objU2 : null;
                    jc3Var2.n(cq0Var != null ? cq0Var.a : null);
                }
                return rt4Var;
            }
            it1 it1Var = (it1) objU;
            if (it1Var.i) {
                while (true) {
                    Unsafe unsafe = ur.a;
                    long j = m;
                    rc3Var = this;
                    jc3Var2 = jc3Var;
                    if (unsafe.compareAndSwapObject(rc3Var, j, objU, jc3Var2)) {
                        break loop0;
                    }
                    if (unsafe.getObjectVolatile(rc3Var, j) != objU) {
                        break;
                    }
                    this = rc3Var;
                    jc3Var = jc3Var2;
                }
            } else {
                rc3Var = this;
                jc3Var2 = jc3Var;
                rc3Var.l0(it1Var);
            }
            this = rc3Var;
            jc3Var = jc3Var2;
        }
        return jc3Var2;
    }

    public boolean b0() {
        return this instanceof s50;
    }

    @Override // defpackage.fc3
    public boolean c() {
        Object objU = U();
        return (objU instanceof t23) && ((t23) objU).c();
    }

    public final boolean c0(Object obj) {
        Object objP0;
        do {
            objP0 = p0(U(), obj);
            if (objP0 == e58.A) {
                return false;
            }
            if (objP0 == e58.B) {
                return true;
            }
        } while (objP0 == e58.C);
        s(objP0);
        return true;
    }

    @Override // defpackage.fc3
    public final Object d0(cy0 cy0Var) {
        Object objU;
        Unit unit;
        do {
            objU = U();
            boolean z = objU instanceof t23;
            unit = Unit.a;
            if (!z) {
                be1.S(cy0Var.getContext());
                return unit;
            }
        } while (n0(objU) < 0);
        me0 me0Var = new me0(1, zc1.I(cy0Var));
        me0Var.t();
        me0Var.w(new fe0(be1.e0(this, true, new kx5(me0Var)), (byte) 2));
        Object objR = me0Var.r();
        vz0 vz0Var = vz0.i;
        if (objR != vz0Var) {
            objR = unit;
        }
        return objR == vz0Var ? objR : unit;
    }

    @Override // defpackage.fc3
    public void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new gc3(D(), null, this);
        }
        y(cancellationException);
    }

    public final Object e0(Object obj) {
        Object objP0;
        do {
            objP0 = p0(U(), obj);
            if (objP0 == e58.A) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                cq0 cq0Var = obj instanceof cq0 ? (cq0) obj : null;
                throw new IllegalStateException(str, cq0Var != null ? cq0Var.a : null);
            }
        } while (objP0 == e58.C);
        return objP0;
    }

    public String f0() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.jz0
    public final kz0 getKey() {
        return yr1.v;
    }

    public Object h() {
        return L();
    }

    public final void h0(mt4 mt4Var, Throwable th) {
        i0(th);
        mt4Var.d(new hp3(4), 4);
        Object objH = mt4Var.h();
        objH.getClass();
        dq0 dq0Var = null;
        for (ts3 ts3VarI = (ts3) objH; !ts3VarI.equals(mt4Var); ts3VarI = ts3VarI.i()) {
            if ((ts3VarI instanceof jc3) && ((jc3) ts3VarI).m()) {
                try {
                    ((jc3) ts3VarI).n(th);
                } catch (Throwable th2) {
                    if (dq0Var != null) {
                        bc1.f(dq0Var, th2);
                    } else {
                        dq0Var = new dq0("Exception in completion handler " + ts3VarI + " for " + this, th2);
                    }
                }
            }
        }
        if (dq0Var != null) {
            Y(dq0Var);
        }
        z(th);
    }

    public void i0(Throwable th) {
    }

    @Override // defpackage.fc3
    public final boolean isCancelled() {
        Object objU = U();
        if (objU instanceof cq0) {
            return true;
        }
        return (objU instanceof mc3) && ((mc3) objU).e();
    }

    public void j0(Object obj) {
    }

    public void k0() {
    }

    public final void l0(it1 it1Var) {
        mt4 mt4Var = new mt4();
        Object s23Var = it1Var.i ? mt4Var : new s23(mt4Var);
        while (true) {
            Unsafe unsafe = ur.a;
            long j = m;
            rc3 rc3Var = this;
            it1 it1Var2 = it1Var;
            if (unsafe.compareAndSwapObject(rc3Var, j, it1Var2, s23Var) || unsafe.getObjectVolatile(rc3Var, j) != it1Var2) {
                return;
            }
            this = rc3Var;
            it1Var = it1Var2;
        }
    }

    public final void m0(jc3 jc3Var) {
        jc3 jc3Var2;
        rc3 rc3Var;
        mt4 mt4Var = new mt4();
        Unsafe unsafe = ur.a;
        unsafe.putObjectVolatile(mt4Var, ts3.m, jc3Var);
        long j = ts3.i;
        unsafe.putObjectVolatile(mt4Var, j, jc3Var);
        loop0: while (true) {
            if (jc3Var.h() != jc3Var) {
                jc3Var2 = jc3Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ur.a;
                jc3Var2 = jc3Var;
                if (unsafe2.compareAndSwapObject(jc3Var2, ts3.i, jc3Var, mt4Var)) {
                    mt4Var.g(jc3Var2);
                    break loop0;
                }
                rc3Var = this;
                jc3Var = jc3Var2;
                if (unsafe2.getObjectVolatile(jc3Var2, j) != jc3Var2) {
                    break;
                } else {
                    this = rc3Var;
                }
            }
            this = rc3Var;
        }
        ts3 ts3VarI = jc3Var2.i();
        while (true) {
            Unsafe unsafe3 = ur.a;
            long j2 = m;
            rc3 rc3Var2 = this;
            if (unsafe3.compareAndSwapObject(rc3Var2, j2, jc3Var2, ts3VarI) || unsafe3.getObjectVolatile(rc3Var2, j2) != jc3Var2) {
                return;
            } else {
                this = rc3Var2;
            }
        }
    }

    @Override // defpackage.fc3
    public final fh1 n(sf2 sf2Var, boolean z, boolean z2) {
        return a0(z2, z ? new ob3(sf2Var) : new pb3(sf2Var));
    }

    public final int n0(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof it1;
        long j = m;
        if (z) {
            if (((it1) obj).i) {
                return 0;
            }
            it1 it1Var = e58.G;
            do {
                unsafe2 = ur.a;
                if (unsafe2.compareAndSwapObject(this, m, obj, it1Var)) {
                    k0();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof s23)) {
            return 0;
        }
        mt4 mt4Var = ((s23) obj).i;
        do {
            unsafe = ur.a;
            if (unsafe.compareAndSwapObject(this, m, obj, mt4Var)) {
                k0();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    public final Object p0(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof t23)) {
            return e58.A;
        }
        if (((obj instanceof it1) || (obj instanceof jc3)) && !(obj instanceof oj0) && !(obj2 instanceof cq0)) {
            t23 t23Var = (t23) obj;
            Object u23Var = obj2 instanceof t23 ? new u23((t23) obj2) : obj2;
            do {
                unsafe = ur.a;
                j = m;
                if (unsafe.compareAndSwapObject(this, j, t23Var, u23Var)) {
                    i0(null);
                    j0(obj2);
                    H(t23Var, obj2);
                    return obj2;
                }
            } while (unsafe.getObjectVolatile(this, j) == t23Var);
            return e58.C;
        }
        t23 t23Var2 = (t23) obj;
        mt4 mt4VarQ = Q(t23Var2);
        if (mt4VarQ == null) {
            return e58.C;
        }
        mc3 mc3Var = t23Var2 instanceof mc3 ? (mc3) t23Var2 : null;
        if (mc3Var == null) {
            mc3Var = new mc3(mt4VarQ, null);
        }
        mc3 mc3Var2 = mc3Var;
        synchronized (mc3Var2) {
            if (mc3Var2.f()) {
                return e58.A;
            }
            ur.a.putIntVolatile(mc3Var2, mc3.n, 1);
            if (mc3Var2 != t23Var2) {
                while (true) {
                    Unsafe unsafe2 = ur.a;
                    long j2 = m;
                    if (unsafe2.compareAndSwapObject(this, j2, t23Var2, mc3Var2)) {
                        break;
                    }
                    if (unsafe2.getObjectVolatile(this, j2) != t23Var2) {
                        return e58.C;
                    }
                }
            }
            boolean zE = mc3Var2.e();
            cq0 cq0Var = obj2 instanceof cq0 ? (cq0) obj2 : null;
            if (cq0Var != null) {
                mc3Var2.a(cq0Var.a);
            }
            Throwable thD = zE ? null : mc3Var2.d();
            if (thD != null) {
                h0(mt4VarQ, thD);
            }
            oj0 oj0VarG0 = g0(mt4VarQ);
            if (oj0VarG0 != null && q0(mc3Var2, oj0VarG0, obj2)) {
                return e58.B;
            }
            mt4VarQ.d(new hp3(2), 2);
            oj0 oj0VarG1 = g0(mt4VarQ);
            return (oj0VarG1 == null || !q0(mc3Var2, oj0VarG1, obj2)) ? J(mc3Var2, obj2) : e58.B;
        }
    }

    public final boolean q0(mc3 mc3Var, oj0 oj0Var, Object obj) {
        while (be1.e0(oj0Var.p, false, new lc3(this, mc3Var, oj0Var, obj)) == rt4.i) {
            oj0Var = g0(oj0Var);
            if (oj0Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.fc3
    public final nj0 r(rc3 rc3Var) {
        rc3 rc3Var2;
        oj0 oj0Var = new oj0(rc3Var);
        oj0Var.o = this;
        loop0: while (true) {
            Object objU = this.U();
            if (objU instanceof it1) {
                it1 it1Var = (it1) objU;
                if (it1Var.i) {
                    while (true) {
                        Unsafe unsafe = ur.a;
                        long j = m;
                        rc3Var2 = this;
                        if (unsafe.compareAndSwapObject(rc3Var2, j, objU, oj0Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(rc3Var2, j) != objU) {
                            break;
                        }
                        this = rc3Var2;
                    }
                } else {
                    rc3Var2 = this;
                    rc3Var2.l0(it1Var);
                }
                this = rc3Var2;
            } else {
                rc3Var2 = this;
                boolean z = objU instanceof t23;
                rt4 rt4Var = rt4.i;
                Throwable thD = null;
                if (!z) {
                    Object objU2 = rc3Var2.U();
                    cq0 cq0Var = objU2 instanceof cq0 ? (cq0) objU2 : null;
                    oj0Var.n(cq0Var != null ? cq0Var.a : null);
                    return rt4Var;
                }
                mt4 mt4VarB = ((t23) objU).b();
                if (mt4VarB != null) {
                    if (mt4VarB.d(oj0Var, 7)) {
                        break;
                    }
                    boolean zD = mt4VarB.d(oj0Var, 3);
                    Object objU3 = rc3Var2.U();
                    if (objU3 instanceof mc3) {
                        thD = ((mc3) objU3).d();
                    } else {
                        cq0 cq0Var2 = objU3 instanceof cq0 ? (cq0) objU3 : null;
                        if (cq0Var2 != null) {
                            thD = cq0Var2.a;
                        }
                    }
                    oj0Var.n(thD);
                    if (zD) {
                        break;
                    }
                    return rt4Var;
                }
                rc3Var2.m0((jc3) objU);
                this = rc3Var2;
            }
        }
        return oj0Var;
    }

    public void s(Object obj) {
    }

    @Override // defpackage.fc3
    public final boolean start() {
        int iN0;
        do {
            iN0 = n0(U());
            if (iN0 == 0) {
                return false;
            }
        } while (iN0 != 1);
        return true;
    }

    public void t(Object obj) {
        s(obj);
    }

    public final String toString() {
        return (f0() + '{' + o0(U()) + '}') + '@' + f18.t(this);
    }

    public final Object u(cy0 cy0Var) {
        Object objU;
        do {
            objU = U();
            if (!(objU instanceof t23)) {
                if (objU instanceof cq0) {
                    throw ((cq0) objU).a;
                }
                return e58.D(objU);
            }
        } while (n0(objU) < 0);
        kc3 kc3Var = new kc3(zc1.I(cy0Var), this);
        kc3Var.t();
        kc3Var.w(new fe0(be1.e0(this, true, new jx5(kc3Var)), (byte) 2));
        return kc3Var.r();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
      0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[Catch: all -> 0x005f, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb A[LOOP:2: B:56:0x00b2->B:63:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean v(Object obj) {
        rc3 rc3Var;
        Throwable thI;
        Object objU;
        Throwable thD;
        oh1 oh1Var;
        Object objP0;
        t23 t23Var;
        mt4 mt4VarQ;
        mc3 mc3Var;
        Unsafe unsafe;
        long j;
        Object objP1 = e58.A;
        if (P()) {
            do {
                Object objU2 = U();
                if (!(objU2 instanceof t23) || ((objU2 instanceof mc3) && ((mc3) objU2).f())) {
                    objP1 = e58.A;
                    break;
                }
                objP1 = p0(objU2, new cq0(I(obj), false));
            } while (objP1 == e58.C);
            if (objP1 != e58.B) {
                if (objP1 == e58.A) {
                    thI = null;
                    loop1: while (true) {
                        objU = this.U();
                        if (objU instanceof mc3) {
                            if (objU instanceof t23) {
                                if (thI == null) {
                                    thI = this.I(obj);
                                }
                                t23Var = (t23) objU;
                                if (t23Var.c()) {
                                    mt4VarQ = this.Q(t23Var);
                                    if (mt4VarQ == null) {
                                        rc3Var = this;
                                    } else {
                                        mc3Var = new mc3(mt4VarQ, thI);
                                        while (true) {
                                            unsafe = ur.a;
                                            j = m;
                                            rc3Var = this;
                                            if (unsafe.compareAndSwapObject(rc3Var, j, t23Var, mc3Var)) {
                                                rc3Var.h0(mt4VarQ, thI);
                                                objP0 = e58.A;
                                            } else if (unsafe.getObjectVolatile(rc3Var, j) != t23Var) {
                                                this = rc3Var;
                                            }
                                        }
                                    }
                                    this = rc3Var;
                                } else {
                                    rc3Var = this;
                                    objP0 = rc3Var.p0(objU, new cq0(thI, false));
                                    if (objP0 != e58.A) {
                                        lo0.m(objU, "Cannot happen in ");
                                        return false;
                                    }
                                    if (objP0 != e58.C) {
                                        this = rc3Var;
                                    }
                                }
                            } else {
                                rc3Var = this;
                                objP0 = e58.D;
                            }
                            objP1 = objP0;
                            break;
                        }
                        synchronized (objU) {
                            if (ur.a.getObjectVolatile((mc3) objU, mc3.m) == e58.E) {
                                oh1Var = e58.D;
                            } else {
                                boolean zE = ((mc3) objU).e();
                                if (obj == null || !zE) {
                                    if (thI == null) {
                                        thI = this.I(obj);
                                    }
                                    ((mc3) objU).a(thI);
                                }
                                thD = zE ? null : ((mc3) objU).d();
                                if (thD != null) {
                                    this.h0(((mc3) objU).i, thD);
                                }
                                oh1Var = e58.A;
                            }
                        }
                        rc3Var = this;
                        objP1 = oh1Var;
                        break;
                    }
                }
                rc3Var = this;
                if (objP1 != e58.A && objP1 != e58.B) {
                    if (objP1 == e58.D) {
                        return false;
                    }
                    rc3Var.s(objP1);
                    return true;
                }
            }
        } else {
            if (objP1 == e58.A) {
                thI = null;
                loop1: while (true) {
                    objU = this.U();
                    if (objU instanceof mc3) {
                        if (objU instanceof t23) {
                            if (thI == null) {
                                thI = this.I(obj);
                            }
                            t23Var = (t23) objU;
                            if (t23Var.c()) {
                                mt4VarQ = this.Q(t23Var);
                                if (mt4VarQ == null) {
                                    rc3Var = this;
                                } else {
                                    mc3Var = new mc3(mt4VarQ, thI);
                                    while (true) {
                                        unsafe = ur.a;
                                        j = m;
                                        rc3Var = this;
                                        if (unsafe.compareAndSwapObject(rc3Var, j, t23Var, mc3Var)) {
                                            rc3Var.h0(mt4VarQ, thI);
                                            objP0 = e58.A;
                                        } else if (unsafe.getObjectVolatile(rc3Var, j) != t23Var) {
                                            this = rc3Var;
                                        }
                                    }
                                }
                                this = rc3Var;
                            } else {
                                rc3Var = this;
                                objP0 = rc3Var.p0(objU, new cq0(thI, false));
                                if (objP0 != e58.A) {
                                    lo0.m(objU, "Cannot happen in ");
                                    return false;
                                }
                                if (objP0 != e58.C) {
                                    this = rc3Var;
                                }
                            }
                        } else {
                            rc3Var = this;
                            objP0 = e58.D;
                        }
                        objP1 = objP0;
                        break;
                    }
                    synchronized (objU) {
                        if (ur.a.getObjectVolatile((mc3) objU, mc3.m) == e58.E) {
                            oh1Var = e58.D;
                        } else {
                            boolean zE2 = ((mc3) objU).e();
                            if (obj == null) {
                                if (thI == null) {
                                    thI = this.I(obj);
                                }
                                ((mc3) objU).a(thI);
                            } else {
                                if (thI == null) {
                                    thI = this.I(obj);
                                }
                                ((mc3) objU).a(thI);
                            }
                            if (zE2) {
                            }
                            if (thD != null) {
                                this.h0(((mc3) objU).i, thD);
                            }
                            oh1Var = e58.A;
                        }
                        rc3Var = this;
                        objP1 = oh1Var;
                        break;
                    }
                }
            }
            rc3Var = this;
            if (objP1 != e58.A) {
                if (objP1 == e58.D) {
                    return false;
                }
                rc3Var.s(objP1);
                return true;
            }
        }
        return true;
    }

    @Override // defpackage.fc3
    public final CancellationException x() {
        CancellationException cancellationException;
        Object objU = U();
        if (objU instanceof mc3) {
            Throwable thD = ((mc3) objU).d();
            if (thD == null) {
                lo0.m(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
            return cancellationException == null ? new gc3(strConcat, thD, this) : cancellationException;
        }
        if (objU instanceof t23) {
            lo0.m(this, "Job is still new or active: ");
            return null;
        }
        if (!(objU instanceof cq0)) {
            return new gc3(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((cq0) objU).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new gc3(D(), th, this) : cancellationException;
    }

    public void y(Throwable th) {
        v(th);
    }

    public final boolean z(Throwable th) {
        if (b0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        nj0 nj0Var = (nj0) ur.a.getObjectVolatile(this, i);
        if (nj0Var == null || nj0Var == rt4.i) {
            return z;
        }
        return nj0Var.e(th) || z;
    }
}
