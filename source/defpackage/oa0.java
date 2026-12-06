package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oa0 implements xa0, ac0 {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    private volatile int flushBufferSize;
    public final s80 b = new s80();
    public final Object c = new Object();
    volatile /* synthetic */ Object suspensionSlot = ga0.b;
    public final s80 d = new s80();
    public final s80 e = new s80();
    volatile /* synthetic */ Object _closedCause = null;
    private volatile /* synthetic */ Object closeHandler = null;

    static {
        Unsafe unsafe = ur.a;
        h = unsafe.objectFieldOffset(oa0.class.getDeclaredField("suspensionSlot"));
        f = unsafe.objectFieldOffset(oa0.class.getDeclaredField("_closedCause"));
        g = unsafe.objectFieldOffset(oa0.class.getDeclaredField("closeHandler"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xa0
    public final void a(Throwable th) {
        oa0 oa0Var;
        Throwable thA;
        if (this._closedCause != null) {
            return;
        }
        sm0 sm0Var = new sm0(th);
        while (true) {
            Unsafe unsafe = ur.a;
            long j = f;
            oa0Var = this;
            if (unsafe.compareAndSwapObject(oa0Var, j, (Object) null, sm0Var) || unsafe.getObjectVolatile(oa0Var, j) != null) {
                break;
            } else {
                this = oa0Var;
            }
        }
        Throwable th2 = sm0Var.a;
        if (th2 == 0) {
            thA = null;
        } else if (th2 instanceof oy0) {
            thA = ((oy0) th2).a();
        } else {
            thA = th2 instanceof CancellationException ? ac1.a(((CancellationException) th2).getMessage(), sm0Var.a) : new vm0(th2);
        }
        oa0Var.k(thA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xa0
    public final Throwable b() {
        Throwable th;
        sm0 sm0Var = (sm0) this._closedCause;
        if (sm0Var == null || (th = sm0Var.a) == 0) {
            return null;
        }
        if (th instanceof oy0) {
            return ((oy0) th).a();
        }
        return th instanceof CancellationException ? ac1.a(((CancellationException) th).getMessage(), sm0Var.a) : new vm0(th);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba A[LOOP:0: B:28:0x0090->B:35:0x00ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x013c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:79:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x013d -> B:66:0x013f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:79:0x00b4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.xa0
    public final java.lang.Object c(int r21, defpackage.dy0 r22) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa0.c(int, dy0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ac0
    public final s80 d() throws Throwable {
        Throwable thA;
        if (!m()) {
            return this.e;
        }
        sm0 sm0Var = (sm0) this._closedCause;
        if (sm0Var != null) {
            Throwable th = sm0Var.a;
            if (th == 0) {
                thA = null;
            } else if (th instanceof oy0) {
                thA = ((oy0) th).a();
            } else {
                thA = th instanceof CancellationException ? ac1.a(((CancellationException) th).getMessage(), sm0Var.a) : new xm0(th);
            }
            if (thA != null) {
                throw thA;
            }
        }
        throw new xm0(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ac0
    public final Object e(cy0 cy0Var) {
        na0 na0Var;
        sm0 sm0Var;
        if (cy0Var instanceof na0) {
            na0Var = (na0) cy0Var;
            int i = na0Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                na0Var.n = i - Integer.MIN_VALUE;
            } else {
                na0Var = new na0(this, cy0Var);
            }
        } else {
            na0Var = new na0(this, cy0Var);
        }
        Object obj = na0Var.i;
        int i2 = na0Var.n;
        try {
            if (i2 == 0) {
                mt.R(obj);
                na0Var.n = 1;
                Object objF = f(na0Var);
                vz0 vz0Var = vz0.i;
                if (objF == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
            }
            while (true) {
                Unsafe unsafe = ur.a;
                long j = f;
                oa0 oa0Var = this;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(oa0Var, j, (Object) null, sm0Var);
                Unit unit = Unit.a;
                if (zCompareAndSwapObject) {
                    oa0Var.k(null);
                    return unit;
                }
                if (unsafe.getObjectVolatile(oa0Var, j) != null) {
                    return unit;
                }
                this = oa0Var;
            }
        } catch (Throwable unused) {
        }
        sm0Var = l5.q;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2 A[LOOP:0: B:27:0x007d->B:34:0x00a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0114 -> B:66:0x0116). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:30:0x0096
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.ac0
    public final java.lang.Object f(defpackage.cy0 r23) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa0.f(cy0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xa0
    public final s80 g() throws Throwable {
        Throwable thA;
        sm0 sm0Var = (sm0) this._closedCause;
        if (sm0Var != null) {
            Throwable th = sm0Var.a;
            if (th == 0) {
                thA = null;
            } else if (th instanceof oy0) {
                thA = ((oy0) th).a();
            } else {
                thA = th instanceof CancellationException ? ac1.a(((CancellationException) th).getMessage(), sm0Var.a) : new xm0(th);
            }
            if (thA != null) {
                throw thA;
            }
        }
        if (this.d.u()) {
            n();
        }
        return this.d;
    }

    @Override // defpackage.xa0
    public final boolean h() {
        if (b() == null) {
            return m() && this.flushBufferSize == 0 && this.d.u();
        }
        return true;
    }

    @Override // defpackage.ac0
    public final boolean i() {
        return false;
    }

    public final void j() {
        l();
        sm0 sm0Var = l5.q;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = f;
            oa0 oa0Var = this;
            if (unsafe.compareAndSwapObject(oa0Var, j, (Object) null, sm0Var)) {
                oa0Var.k(null);
                return;
            } else if (unsafe.getObjectVolatile(oa0Var, j) != null) {
                return;
            } else {
                this = oa0Var;
            }
        }
    }

    public final void k(Throwable th) {
        fa0 fa0Var;
        if (th != null) {
            fa0Var = new fa0(th);
        } else {
            ka0.a.getClass();
            fa0Var = fc8.q;
        }
        ka0 ka0Var = (ka0) ur.a.getAndSetObject(this, h, fa0Var);
        if (ka0Var instanceof ia0) {
            ((ia0) ka0Var).a(th);
        }
        sf2 sf2Var = (sf2) ur.a.getAndSetObject(this, g, (Object) null);
        if (sf2Var != null) {
            sf2Var.invoke(th);
        }
    }

    public final void l() {
        if (this.e.u()) {
            return;
        }
        synchronized (this.c) {
            s80 s80Var = this.e;
            int i = (int) s80Var.n;
            this.b.w(s80Var);
            this.flushBufferSize += i;
        }
        ka0 ka0Var = (ka0) this.suspensionSlot;
        if (!(ka0Var instanceof ha0)) {
            return;
        }
        ga0 ga0Var = ga0.b;
        while (true) {
            oa0 oa0Var = this;
            if (ur.a.compareAndSwapObject(oa0Var, h, ka0Var, ga0Var)) {
                ((ia0) ka0Var).b();
                return;
            } else if (ur.a.getObjectVolatile(oa0Var, h) != ka0Var) {
                return;
            } else {
                this = oa0Var;
            }
        }
    }

    public final boolean m() {
        return this._closedCause != null;
    }

    public final void n() {
        synchronized (this.c) {
            this.b.x(this.d);
            this.flushBufferSize = 0;
        }
        ka0 ka0Var = (ka0) this.suspensionSlot;
        if (!(ka0Var instanceof ja0)) {
            return;
        }
        ga0 ga0Var = ga0.b;
        while (true) {
            oa0 oa0Var = this;
            if (ur.a.compareAndSwapObject(oa0Var, h, ka0Var, ga0Var)) {
                ((ia0) ka0Var).b();
                return;
            } else if (ur.a.getObjectVolatile(oa0Var, h) != ka0Var) {
                return;
            } else {
                this = oa0Var;
            }
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }
}
