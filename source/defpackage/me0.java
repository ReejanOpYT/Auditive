package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class me0 extends rg1 implements le0, wz0, gq7 {
    public static final /* synthetic */ long q;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final cy0 o;
    public final lz0 p;

    static {
        Unsafe unsafe = ur.a;
        q = unsafe.objectFieldOffset(me0.class.getDeclaredField("_decisionAndIndex$volatile"));
        s = unsafe.objectFieldOffset(me0.class.getDeclaredField("_state$volatile"));
        r = unsafe.objectFieldOffset(me0.class.getDeclaredField("_parentHandle$volatile"));
    }

    public me0(int i, cy0 cy0Var) {
        super(i);
        this.o = cy0Var;
        this.p = cy0Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = d5.i;
    }

    public static Object D(bu4 bu4Var, Object obj, int i, ig2 ig2Var) {
        if (obj instanceof cq0) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (ig2Var != null || (bu4Var instanceof ge0)) {
            return new aq0(obj, bu4Var instanceof ge0 ? (ge0) bu4Var : null, ig2Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void y(bu4 bu4Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + bu4Var + ", already has " + obj).toString());
    }

    public final void A() {
        me0 me0Var;
        cy0 cy0Var = this.o;
        Throwable th = null;
        pg1 pg1Var = cy0Var instanceof pg1 ? (pg1) cy0Var : null;
        if (pg1Var != null) {
            long j = pg1.s;
            loop0: while (true) {
                Object objectVolatile = ur.a.getObjectVolatile(pg1Var, j);
                oh1 oh1Var = b70.R0;
                if (objectVolatile == oh1Var) {
                    while (true) {
                        Unsafe unsafe = ur.a;
                        me0 me0Var2 = this;
                        me0Var = me0Var2;
                        if (unsafe.compareAndSwapObject(pg1Var, pg1.s, oh1Var, me0Var2)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(pg1Var, j) != oh1Var) {
                            break;
                        } else {
                            this = me0Var;
                        }
                    }
                    this = me0Var;
                } else {
                    me0Var = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        lo0.m(objectVolatile, "Inconsistent state ");
                        return;
                    }
                    while (true) {
                        Unsafe unsafe2 = ur.a;
                        if (unsafe2.compareAndSwapObject(pg1Var, pg1.s, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                            break;
                        } else if (unsafe2.getObjectVolatile(pg1Var, j) != objectVolatile) {
                            ed0.j("Failed requirement.");
                            return;
                        }
                    }
                }
            }
            if (th == null) {
                return;
            }
            me0Var.n();
            me0Var.a(th);
        }
    }

    public final void B(Object obj, int i, ig2 ig2Var) {
        me0 me0Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = s;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof bu4)) {
                me0 me0Var2 = this;
                if (objectVolatile instanceof oe0) {
                    oe0 oe0Var = (oe0) objectVolatile;
                    if (unsafe.compareAndSwapInt(oe0Var, oe0.c, 0, 1)) {
                        if (ig2Var != null) {
                            me0Var2.k(ig2Var, oe0Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                lo0.m(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objD = D((bu4) objectVolatile, obj, i, ig2Var);
            while (true) {
                Unsafe unsafe2 = ur.a;
                me0Var = this;
                if (unsafe2.compareAndSwapObject(me0Var, s, objectVolatile, objD)) {
                    if (!me0Var.x()) {
                        me0Var.n();
                    }
                    me0Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(me0Var, j) != objectVolatile) {
                    break;
                } else {
                    this = me0Var;
                }
            }
            this = me0Var;
        }
    }

    public final void C(nz0 nz0Var) {
        cy0 cy0Var = this.o;
        pg1 pg1Var = cy0Var instanceof pg1 ? (pg1) cy0Var : null;
        B(Unit.a, (pg1Var != null ? pg1Var.o : null) == nz0Var ? 4 : this.n, null);
    }

    public final oh1 E(Object obj, ig2 ig2Var) {
        me0 me0Var;
        oh1 oh1Var = o90.d;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = s;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof bu4)) {
                return null;
            }
            Object objD = D((bu4) objectVolatile, obj, this.n, ig2Var);
            while (true) {
                Unsafe unsafe2 = ur.a;
                me0Var = this;
                if (unsafe2.compareAndSwapObject(me0Var, s, objectVolatile, objD)) {
                    if (!me0Var.x()) {
                        me0Var.n();
                    }
                    return oh1Var;
                }
                if (unsafe2.getObjectVolatile(me0Var, j) != objectVolatile) {
                    break;
                }
                this = me0Var;
            }
            this = me0Var;
        }
    }

    @Override // defpackage.le0
    public final boolean a(Throwable th) {
        Throwable cancellationException;
        me0 me0Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = s;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof bu4)) {
                return false;
            }
            boolean z = (objectVolatile instanceof ge0) || (objectVolatile instanceof k76);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            oe0 oe0Var = new oe0(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = ur.a;
                me0Var = this;
                if (unsafe2.compareAndSwapObject(me0Var, s, objectVolatile, oe0Var)) {
                    bu4 bu4Var = (bu4) objectVolatile;
                    if (bu4Var instanceof ge0) {
                        me0Var.j((ge0) objectVolatile, th);
                    } else if (bu4Var instanceof k76) {
                        me0Var.l((k76) objectVolatile, th);
                    }
                    if (!me0Var.x()) {
                        me0Var.n();
                    }
                    me0Var.o(me0Var.n);
                    return true;
                }
                if (unsafe2.getObjectVolatile(me0Var, j) != objectVolatile) {
                    break;
                }
                this = me0Var;
            }
            this = me0Var;
        }
    }

    @Override // defpackage.gq7
    public final void b(k76 k76Var, int i) {
        while (true) {
            Unsafe unsafe = ur.a;
            long j = q;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                ed0.l("invokeOnCancellation should be called at most once");
                return;
            }
            me0 me0Var = this;
            if (unsafe.compareAndSwapInt(me0Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                me0Var.w(k76Var);
                return;
            }
            this = me0Var;
        }
    }

    @Override // defpackage.rg1
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        me0 me0Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = s;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof bu4) {
                ed0.l("Not completed");
                return;
            }
            if (objectVolatile instanceof cq0) {
                return;
            }
            if (objectVolatile instanceof aq0) {
                aq0 aq0Var = (aq0) objectVolatile;
                if (aq0Var.e != null) {
                    ed0.l("Must be called at most once");
                    return;
                }
                aq0 aq0VarA = aq0.a(aq0Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ur.a;
                    me0 me0Var2 = this;
                    if (unsafe2.compareAndSwapObject(me0Var2, s, objectVolatile, aq0VarA)) {
                        ge0 ge0Var = aq0Var.b;
                        if (ge0Var != null) {
                            me0Var2.j(ge0Var, cancellationException);
                        }
                        ig2 ig2Var = aq0Var.c;
                        if (ig2Var != null) {
                            me0Var2.k(ig2Var, cancellationException, aq0Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(me0Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        me0Var = me0Var2;
                        break;
                    }
                    this = me0Var2;
                }
            } else {
                me0 me0Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                aq0 aq0Var2 = new aq0(objectVolatile, (ge0) null, (ig2) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    aq0 aq0Var3 = aq0Var2;
                    Unsafe unsafe3 = ur.a;
                    me0Var = me0Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(me0Var, s, objectVolatile, aq0Var3);
                    aq0Var2 = aq0Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(me0Var, j) != objectVolatile) {
                        break;
                    } else {
                        me0Var3 = me0Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = me0Var;
        }
    }

    @Override // defpackage.le0
    public final oh1 d(Object obj, ig2 ig2Var) {
        return E(obj, ig2Var);
    }

    @Override // defpackage.rg1
    public final cy0 e() {
        return this.o;
    }

    @Override // defpackage.rg1
    public final Throwable f(Object obj) {
        Throwable thF = super.f(obj);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    @Override // defpackage.rg1
    public final Object g(Object obj) {
        return obj instanceof aq0 ? ((aq0) obj).a : obj;
    }

    @Override // defpackage.wz0
    public final wz0 getCallerFrame() {
        cy0 cy0Var = this.o;
        if (cy0Var instanceof wz0) {
            return (wz0) cy0Var;
        }
        return null;
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        return this.p;
    }

    @Override // defpackage.rg1
    public final Object i() {
        return s();
    }

    public final void j(ge0 ge0Var, Throwable th) {
        try {
            ge0Var.a(th);
        } catch (Throwable th2) {
            e58.s(this.p, new dq0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(ig2 ig2Var, Throwable th, Object obj) {
        lz0 lz0Var = this.p;
        try {
            ig2Var.invoke(th, obj, lz0Var);
        } catch (Throwable th2) {
            e58.s(lz0Var, new dq0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(k76 k76Var, Throwable th) {
        lz0 lz0Var = this.p;
        int intVolatile = ur.a.getIntVolatile(this, q) & 536870911;
        if (intVolatile == 536870911) {
            ed0.l("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            k76Var.h(intVolatile, lz0Var);
        } catch (Throwable th2) {
            e58.s(lz0Var, new dq0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.le0
    public final void m(Object obj, ig2 ig2Var) {
        B(obj, this.n, ig2Var);
    }

    public final void n() {
        Unsafe unsafe = ur.a;
        long j = r;
        fh1 fh1Var = (fh1) unsafe.getObjectVolatile(this, j);
        if (fh1Var == null) {
            return;
        }
        fh1Var.a();
        unsafe.putObjectVolatile(this, j, rt4.i);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ur.a;
            long j = q;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    ed0.l("Already resumed");
                    return;
                }
                boolean z = i == 4;
                cy0 cy0Var = this.o;
                if (!z && (cy0Var instanceof pg1)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.n;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        pg1 pg1Var = (pg1) cy0Var;
                        nz0 nz0Var = pg1Var.o;
                        lz0 context = pg1Var.p.getContext();
                        if (b70.v(nz0Var, context)) {
                            b70.u(nz0Var, context, this);
                            return;
                        }
                        cw1 cw1VarA = t87.a();
                        if (cw1VarA.n >= 4294967296L) {
                            cw1VarA.j0(this);
                            return;
                        }
                        cw1VarA.k0(true);
                        try {
                            y91.Q(this, cy0Var, true);
                            do {
                            } while (cw1VarA.m0());
                        } catch (Throwable th) {
                            try {
                                this.h(th);
                            } finally {
                                cw1VarA.i0(true);
                            }
                        }
                        return;
                    }
                }
                y91.Q(this, cy0Var, z);
                return;
            }
            me0 me0Var = this;
            if (unsafe.compareAndSwapInt(me0Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = me0Var;
            }
        }
    }

    public Throwable p(rc3 rc3Var) {
        return rc3Var.x();
    }

    @Override // defpackage.le0
    public final void q(Object obj) {
        o(this.n);
    }

    public final Object r() {
        fc3 fc3Var;
        boolean zX = x();
        while (true) {
            Unsafe unsafe = ur.a;
            long j = q;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    ed0.l("Already suspended");
                    return null;
                }
                if (zX) {
                    this.A();
                }
                Object objS = this.s();
                if (objS instanceof cq0) {
                    throw ((cq0) objS).a;
                }
                int i2 = this.n;
                if ((i2 != 1 && i2 != 2) || (fc3Var = (fc3) this.p.T(yr1.v)) == null || fc3Var.c()) {
                    return this.g(objS);
                }
                CancellationException cancellationExceptionX = fc3Var.x();
                this.c(cancellationExceptionX);
                throw cancellationExceptionX;
            }
            me0 me0Var = this;
            if (unsafe.compareAndSwapInt(me0Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((fh1) unsafe.getObjectVolatile(me0Var, r)) == null) {
                    me0Var.u();
                }
                if (zX) {
                    me0Var.A();
                }
                return vz0.i;
            }
            this = me0Var;
        }
    }

    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        Throwable thA = ex5.a(obj);
        if (thA != null) {
            obj = new cq0(thA, false);
        }
        B(obj, this.n, null);
    }

    public final Object s() {
        return ur.a.getObjectVolatile(this, s);
    }

    public final void t() {
        fh1 fh1VarU = u();
        if (fh1VarU == null || (s() instanceof bu4)) {
            return;
        }
        fh1VarU.a();
        ur.a.putObjectVolatile(this, r, rt4.i);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(z());
        sb.append('(');
        sb.append(f18.H(this.o));
        sb.append("){");
        Object objS = s();
        if (objS instanceof bu4) {
            str = "Active";
        } else {
            str = objS instanceof oe0 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(f18.t(this));
        return sb.toString();
    }

    public final fh1 u() {
        fc3 fc3Var = (fc3) this.p.T(yr1.v);
        if (fc3Var == null) {
            return null;
        }
        fh1 fh1VarE0 = be1.e0(fc3Var, true, new mj0(this));
        while (true) {
            Unsafe unsafe = ur.a;
            long j = r;
            me0 me0Var = this;
            if (unsafe.compareAndSwapObject(me0Var, j, (Object) null, fh1VarE0) || unsafe.getObjectVolatile(me0Var, j) != null) {
                break;
            }
            this = me0Var;
        }
        return fh1VarE0;
    }

    public final void v(sf2 sf2Var) {
        w(new fe0(sf2Var, (byte) 1));
    }

    public final void w(bu4 bu4Var) {
        bu4 bu4Var2;
        me0 me0Var;
        me0 me0Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ur.a;
            long j = s;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof d5) {
                while (true) {
                    Unsafe unsafe3 = ur.a;
                    me0 me0Var3 = this;
                    bu4 bu4Var3 = bu4Var;
                    me0Var = me0Var3;
                    bu4Var2 = bu4Var3;
                    if (unsafe3.compareAndSwapObject(me0Var3, s, objectVolatile, bu4Var3)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(me0Var, j) != objectVolatile) {
                        break;
                    }
                    this = me0Var;
                    bu4Var = bu4Var2;
                }
            } else {
                bu4Var2 = bu4Var;
                me0Var = this;
                if ((objectVolatile instanceof ge0) || (objectVolatile instanceof k76)) {
                    y(bu4Var2, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof cq0) {
                    cq0 cq0Var = (cq0) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(cq0Var, cq0.b, 0, 1)) {
                        y(bu4Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof oe0) {
                        Throwable th = cq0Var.a;
                        if (bu4Var2 instanceof ge0) {
                            me0Var.j((ge0) bu4Var2, th);
                            return;
                        } else {
                            me0Var.l((k76) bu4Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof aq0) {
                    aq0 aq0Var = (aq0) objectVolatile;
                    if (aq0Var.b != null) {
                        y(bu4Var2, objectVolatile);
                        throw null;
                    }
                    if (bu4Var2 instanceof k76) {
                        return;
                    }
                    ge0 ge0Var = (ge0) bu4Var2;
                    Throwable th2 = aq0Var.e;
                    if (th2 != null) {
                        me0Var.j(ge0Var, th2);
                        return;
                    }
                    aq0 aq0VarA = aq0.a(aq0Var, ge0Var, null, 29);
                    do {
                        unsafe = ur.a;
                        if (unsafe.compareAndSwapObject(me0Var, s, objectVolatile, aq0VarA)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(me0Var, j) == objectVolatile);
                } else {
                    if (bu4Var2 instanceof k76) {
                        return;
                    }
                    aq0 aq0Var2 = new aq0(objectVolatile, (ge0) bu4Var2, (ig2) null, (Throwable) null, 28);
                    while (true) {
                        aq0 aq0Var3 = aq0Var2;
                        Unsafe unsafe4 = ur.a;
                        me0Var2 = me0Var;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(me0Var2, s, objectVolatile, aq0Var3);
                        aq0Var2 = aq0Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(me0Var2, j) != objectVolatile) {
                            break;
                        } else {
                            me0Var = me0Var2;
                        }
                    }
                }
                this = me0Var2;
                bu4Var = bu4Var2;
            }
            me0Var2 = me0Var;
            this = me0Var2;
            bu4Var = bu4Var2;
        }
    }

    public final boolean x() {
        if (this.n == 2) {
            return ur.a.getObjectVolatile((pg1) this.o, pg1.s) != null;
        }
        return false;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
