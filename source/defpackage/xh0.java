package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xh0 extends g0 implements vh0 {
    public final c90 p;

    public xh0(lz0 lz0Var, c90 c90Var, boolean z, boolean z2) {
        super(lz0Var, z, z2);
        this.p = c90Var;
    }

    @Override // defpackage.sq5
    public final je7 b() {
        return this.p.b();
    }

    @Override // defpackage.rc3, defpackage.fc3
    public final void e(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new gc3(D(), null, this);
        }
        y(cancellationException);
    }

    @Override // defpackage.sq5
    public final Object f() {
        return this.p.f();
    }

    @Override // defpackage.sq5
    public final Object g(cy0 cy0Var) {
        return this.p.g(cy0Var);
    }

    @Override // defpackage.ca6
    public Object i(cy0 cy0Var, Object obj) {
        return this.p.i(cy0Var, obj);
    }

    @Override // defpackage.sq5
    public final x80 iterator() {
        c90 c90Var = this.p;
        c90Var.getClass();
        return new x80(c90Var);
    }

    @Override // defpackage.ca6
    public boolean k(Throwable th) {
        return this.p.c(th, false);
    }

    @Override // defpackage.ca6
    public Object o(Object obj) {
        return this.p.o(obj);
    }

    @Override // defpackage.sq5
    public final Object p(uy6 uy6Var) {
        c90 c90Var = this.p;
        c90Var.getClass();
        return c90.F(c90Var, uy6Var);
    }

    public final void u0(sf2 sf2Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        c90 c90Var = this.p;
        c90Var.getClass();
        long j = c90.x;
        do {
            unsafe = ur.a;
            if (unsafe.compareAndSwapObject(c90Var, c90.x, (Object) null, sf2Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(c90Var, j) == null);
        while (true) {
            Object objectVolatile = ur.a.getObjectVolatile(c90Var, j);
            oh1 oh1Var = e90.q;
            if (objectVolatile != oh1Var) {
                if (objectVolatile == e90.r) {
                    ed0.l("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    lo0.m(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            oh1 oh1Var2 = e90.r;
            do {
                unsafe2 = ur.a;
                if (unsafe2.compareAndSwapObject(c90Var, c90.x, oh1Var, oh1Var2)) {
                    sf2Var.invoke(c90Var.q());
                    return;
                }
            } while (unsafe2.getObjectVolatile(c90Var, j) == oh1Var);
        }
    }

    @Override // defpackage.rc3
    public final void y(Throwable th) {
        CancellationException cancellationException = (CancellationException) th;
        this.p.c(cancellationException, true);
        v(cancellationException);
    }
}
