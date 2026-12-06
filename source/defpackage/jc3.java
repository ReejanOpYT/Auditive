package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jc3 extends ts3 implements fh1, t23 {
    public rc3 o;

    @Override // defpackage.fh1
    public final void a() {
        jc3 jc3Var;
        Unsafe unsafe;
        long j;
        rc3 rc3VarL = l();
        while (true) {
            Object objU = rc3VarL.U();
            if (objU instanceof jc3) {
                if (objU != this) {
                    return;
                }
                it1 it1Var = e58.G;
                do {
                    unsafe = ur.a;
                    j = rc3.m;
                    if (unsafe.compareAndSwapObject(rc3VarL, j, objU, it1Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(rc3VarL, j) == objU);
            } else {
                if (!(objU instanceof t23) || ((t23) objU).b() == null) {
                    return;
                }
                while (true) {
                    Object objH = this.h();
                    if (objH instanceof vu5) {
                        return;
                    }
                    if (objH == this) {
                        return;
                    }
                    objH.getClass();
                    ts3 ts3Var = (ts3) objH;
                    Unsafe unsafe2 = ur.a;
                    long j2 = ts3.n;
                    vu5 vu5Var = (vu5) unsafe2.getObjectVolatile(ts3Var, j2);
                    if (vu5Var == null) {
                        vu5Var = new vu5(ts3Var);
                        unsafe2.putObjectVolatile(ts3Var, j2, vu5Var);
                    }
                    vu5 vu5Var2 = vu5Var;
                    while (true) {
                        Unsafe unsafe3 = ur.a;
                        long j3 = ts3.i;
                        jc3Var = this;
                        if (unsafe3.compareAndSwapObject(jc3Var, j3, objH, vu5Var2)) {
                            ts3Var.f();
                            return;
                        } else if (unsafe3.getObjectVolatile(jc3Var, j3) != objH) {
                            break;
                        } else {
                            this = jc3Var;
                        }
                    }
                    this = jc3Var;
                }
            }
        }
    }

    @Override // defpackage.t23
    public final mt4 b() {
        return null;
    }

    @Override // defpackage.t23
    public final boolean c() {
        return true;
    }

    public final rc3 l() {
        rc3 rc3Var = this.o;
        if (rc3Var != null) {
            return rc3Var;
        }
        ua3.s0("job");
        throw null;
    }

    public boolean m() {
        return true;
    }

    public abstract void n(Throwable th);

    @Override // defpackage.ts3
    public final String toString() {
        return getClass().getSimpleName() + '@' + f18.t(this) + "[job@" + f18.t(l()) + ']';
    }
}
