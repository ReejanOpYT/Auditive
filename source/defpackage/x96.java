package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class x96 {
    public static final /* synthetic */ AtomicLongFieldUpdater n;
    public static final /* synthetic */ AtomicLongFieldUpdater o;
    public static final /* synthetic */ AtomicIntegerFieldUpdater p;
    public static final /* synthetic */ long q;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    public final int i;
    public final js m;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ur.a;
        r = unsafe.objectFieldOffset(x96.class.getDeclaredField("head$volatile"));
        n = AtomicLongFieldUpdater.newUpdater(x96.class, "deqIdx$volatile");
        s = unsafe.objectFieldOffset(x96.class.getDeclaredField("tail$volatile"));
        o = AtomicLongFieldUpdater.newUpdater(x96.class, "enqIdx$volatile");
        p = AtomicIntegerFieldUpdater.newUpdater(x96.class, "_availablePermits$volatile");
        q = unsafe.objectFieldOffset(x96.class.getDeclaredField("_availablePermits$volatile"));
    }

    public x96(int i) {
        this.i = i;
        if (i <= 0) {
            ed0.d(gn4.l(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            ed0.d(gn4.l(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        aa6 aa6Var = new aa6(0L, null, 2);
        this.head$volatile = aa6Var;
        this.tail$volatile = aa6Var;
        this._availablePermits$volatile = i;
        this.m = new js((Object) this, (byte) 12);
    }

    public final Object a(cy0 cy0Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = p;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.i;
        } while (andDecrement > i);
        Unit unit = Unit.a;
        if (andDecrement <= 0) {
            me0 me0VarQ = e58.q(zc1.I(cy0Var));
            try {
                if (!b(me0VarQ)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i) {
                            if (andDecrement2 > 0) {
                                me0VarQ.m(unit, this.m);
                                break;
                            }
                            if (b(me0VarQ)) {
                                break;
                            }
                        }
                    }
                }
                Object objR = me0VarQ.r();
                vz0 vz0Var = vz0.i;
                if (objR != vz0Var) {
                    objR = unit;
                }
                if (objR == vz0Var) {
                    return objR;
                }
            } catch (Throwable th) {
                me0VarQ.A();
                throw th;
            }
        }
        return unit;
    }

    public final boolean b(gq7 gq7Var) {
        Object objL;
        Unsafe unsafe;
        x96 x96Var = this;
        Unsafe unsafe2 = ur.a;
        long j = s;
        aa6 aa6Var = (aa6) unsafe2.getObjectVolatile(x96Var, j);
        long andIncrement = o.getAndIncrement(x96Var);
        v96 v96Var = v96.i;
        long j2 = andIncrement / ((long) z96.f);
        loop0: while (true) {
            objL = u14.l(aa6Var, j2, v96Var);
            if (be1.g0(objL)) {
                break;
            }
            k76 k76VarC0 = be1.c0(objL);
            while (true) {
                k76 k76Var = (k76) ur.a.getObjectVolatile(x96Var, j);
                if (k76Var.o >= k76VarC0.o) {
                    x96Var = this;
                    break loop0;
                }
                if (!k76VarC0.j()) {
                    break;
                }
                do {
                    unsafe = ur.a;
                    x96Var = this;
                    if (unsafe.compareAndSwapObject(x96Var, s, k76Var, k76VarC0)) {
                        if (!k76Var.f()) {
                            break loop0;
                        }
                        k76Var.e();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(x96Var, j) == k76Var);
                if (k76VarC0.f()) {
                    k76VarC0.e();
                }
            }
            x96Var = this;
        }
        aa6 aa6Var2 = (aa6) be1.c0(objL);
        AtomicReferenceArray atomicReferenceArray = aa6Var2.r;
        int i = (int) (andIncrement % ((long) z96.f));
        while (!atomicReferenceArray.compareAndSet(i, null, gq7Var)) {
            if (atomicReferenceArray.get(i) != null) {
                oh1 oh1Var = z96.b;
                oh1 oh1Var2 = z96.c;
                while (!atomicReferenceArray.compareAndSet(i, oh1Var, oh1Var2)) {
                    if (atomicReferenceArray.get(i) != oh1Var) {
                        return false;
                    }
                }
                ((le0) gq7Var).m(Unit.a, x96Var.m);
                return true;
            }
        }
        gq7Var.b(aa6Var2, i);
        return true;
    }

    public final void d() {
        Unsafe unsafe;
        long j;
        int intVolatile;
        int i;
        Object objL;
        boolean z;
        Unsafe unsafe2;
        do {
            int andIncrement = p.getAndIncrement(this);
            int i2 = this.i;
            if (andIncrement >= i2) {
                do {
                    unsafe = ur.a;
                    j = q;
                    intVolatile = unsafe.getIntVolatile(this, j);
                    i = this.i;
                    if (intVolatile <= i) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j, intVolatile, i));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = ur.a;
            long j2 = r;
            aa6 aa6Var = (aa6) unsafe3.getObjectVolatile(this, j2);
            long andIncrement2 = n.getAndIncrement(this);
            long j3 = andIncrement2 / ((long) z96.f);
            w96 w96Var = w96.i;
            while (true) {
                objL = u14.l(aa6Var, j3, w96Var);
                if (!be1.g0(objL)) {
                    k76 k76VarC0 = be1.c0(objL);
                    while (true) {
                        k76 k76Var = (k76) ur.a.getObjectVolatile(this, j2);
                        if (k76Var.o >= k76VarC0.o) {
                            break;
                        }
                        if (!k76VarC0.j()) {
                            break;
                        }
                        do {
                            unsafe2 = ur.a;
                            if (unsafe2.compareAndSwapObject(this, r, k76Var, k76VarC0)) {
                                if (!k76Var.f()) {
                                    break;
                                }
                                k76Var.e();
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(this, j2) == k76Var);
                        if (k76VarC0.f()) {
                            k76VarC0.e();
                        }
                    }
                } else {
                    break;
                }
            }
            aa6 aa6Var2 = (aa6) be1.c0(objL);
            AtomicReferenceArray atomicReferenceArray = aa6Var2.r;
            aa6Var2.b();
            z = false;
            if (aa6Var2.o <= j3) {
                int i3 = (int) (andIncrement2 % ((long) z96.f));
                Object andSet = atomicReferenceArray.getAndSet(i3, z96.b);
                if (andSet == null) {
                    int i4 = z96.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            oh1 oh1Var = z96.b;
                            oh1 oh1Var2 = z96.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i3, oh1Var, oh1Var2)) {
                                    z = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i3) == oh1Var);
                            z = !z;
                            break;
                        }
                        if (atomicReferenceArray.get(i3) == z96.c) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                } else if (andSet != z96.e) {
                    boolean z2 = andSet instanceof le0;
                    Unit unit = Unit.a;
                    if (z2) {
                        le0 le0Var = (le0) andSet;
                        oh1 oh1VarD = le0Var.d(unit, this.m);
                        if (oh1VarD != null) {
                            le0Var.q(oh1VarD);
                            z = true;
                            break;
                            break;
                        }
                    } else if (!(andSet instanceof a86)) {
                        lo0.m(andSet, "unexpected: ");
                        return;
                    } else if (((a86) andSet).i(this, unit) == 0) {
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }
}
