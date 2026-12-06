package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cn4 extends x96 implements an4 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(cn4.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long u = ur.a.objectFieldOffset(cn4.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public cn4() {
        super(1);
        this.owner$volatile = l13.H;
    }

    @Override // defpackage.an4
    public final Object c(cy0 cy0Var) {
        boolean zTryLock = tryLock();
        Unit unit = Unit.a;
        if (!zTryLock) {
            me0 me0VarQ = e58.q(zc1.I(cy0Var));
            try {
                bn4 bn4Var = new bn4(this, me0VarQ);
                while (true) {
                    int andDecrement = x96.p.getAndDecrement(this);
                    if (andDecrement <= this.i) {
                        if (andDecrement > 0) {
                            bn4Var.m(unit, this.m);
                            break;
                        }
                        if (b(bn4Var)) {
                            break;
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

    @Override // defpackage.an4
    public final void e(Object obj) {
        while (this.f()) {
            Unsafe unsafe = ur.a;
            long j = u;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            oh1 oh1Var = l13.H;
            if (objectVolatile != oh1Var) {
                if (objectVolatile != obj && obj != null) {
                    b54.g("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    cn4 cn4Var = this;
                    if (ur.a.compareAndSwapObject(cn4Var, u, objectVolatile, oh1Var)) {
                        cn4Var.d();
                        return;
                    } else {
                        if (ur.a.getObjectVolatile(cn4Var, j) != objectVolatile) {
                            this = cn4Var;
                            break;
                        }
                        this = cn4Var;
                    }
                }
            }
        }
        ed0.l("This mutex is not locked");
    }

    public final boolean f() {
        return Math.max(ur.a.getIntVolatile(this, x96.q), 0) == 0;
    }

    public final String toString() {
        return "Mutex@" + f18.t(this) + "[isLocked=" + f() + ",owner=" + ur.a.getObjectVolatile(this, u) + ']';
    }

    @Override // defpackage.an4
    public final boolean tryLock() {
        cn4 cn4Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = x96.q;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.i) {
                while (true) {
                    Unsafe unsafe2 = ur.a;
                    long j2 = x96.q;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i = this.i;
                    if (intVolatile2 <= i) {
                        cn4Var = this;
                        break;
                    }
                    cn4 cn4Var2 = this;
                    cn4Var = cn4Var2;
                    if (unsafe2.compareAndSwapInt(cn4Var2, j2, intVolatile2, i)) {
                        break;
                    }
                    this = cn4Var;
                }
            } else {
                cn4Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(cn4Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(cn4Var, u, (Object) null);
                    return true;
                }
            }
            this = cn4Var;
        }
    }
}
