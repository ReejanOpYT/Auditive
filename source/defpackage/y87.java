package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y87 extends jc3 {
    public static final /* synthetic */ long r = ur.a.objectFieldOffset(y87.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread p = Thread.currentThread();
    public fh1 q;

    public static void p(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // defpackage.jc3
    public final boolean m() {
        return true;
    }

    @Override // defpackage.jc3
    public final void n(Throwable th) {
        while (true) {
            Unsafe unsafe = ur.a;
            long j = r;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                p(intVolatile);
                throw null;
            }
            y87 y87Var = this;
            if (unsafe.compareAndSwapInt(y87Var, r, intVolatile, 2)) {
                y87Var.p.interrupt();
                unsafe.putIntVolatile(y87Var, j, 3);
                return;
            }
            this = y87Var;
        }
    }

    public final void o() {
        y87 y87Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = r;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                y87Var = this;
                if (unsafe.compareAndSwapInt(y87Var, j, intVolatile, 1)) {
                    fh1 fh1Var = y87Var.q;
                    if (fh1Var != null) {
                        fh1Var.a();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        p(intVolatile);
                        throw null;
                    }
                }
                y87Var = this;
            }
            this = y87Var;
        }
    }
}
