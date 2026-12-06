package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ys3 {
    public static final /* synthetic */ long a = ur.a.objectFieldOffset(ys3.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new at3(8, false);

    public final boolean a(Runnable runnable) {
        ys3 ys3Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = a;
            at3 at3Var = (at3) unsafe.getObjectVolatile(this, j);
            int iA = at3Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                at3 at3VarC = at3Var.c();
                while (true) {
                    Unsafe unsafe2 = ur.a;
                    ys3Var = this;
                    if (unsafe2.compareAndSwapObject(ys3Var, a, at3Var, at3VarC) || unsafe2.getObjectVolatile(ys3Var, j) != at3Var) {
                        break;
                    }
                    this = ys3Var;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                ys3Var = this;
            }
            this = ys3Var;
        }
    }

    public final void b() {
        ys3 ys3Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = a;
            at3 at3Var = (at3) unsafe.getObjectVolatile(this, j);
            if (at3Var.b()) {
                return;
            }
            at3 at3VarC = at3Var.c();
            while (true) {
                ys3Var = this;
                if (ur.a.compareAndSwapObject(ys3Var, a, at3Var, at3VarC) || ur.a.getObjectVolatile(ys3Var, j) != at3Var) {
                    break;
                } else {
                    this = ys3Var;
                }
            }
            this = ys3Var;
        }
    }

    public final int c() {
        at3 at3Var = (at3) ur.a.getObjectVolatile(this, a);
        at3Var.getClass();
        long longVolatile = ur.a.getLongVolatile(at3Var, at3.g);
        return 1073741823 & (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile)));
    }

    public final Object d() {
        ys3 ys3Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = a;
            at3 at3Var = (at3) unsafe.getObjectVolatile(this, j);
            Object objD = at3Var.d();
            if (objD != at3.e) {
                return objD;
            }
            at3 at3VarC = at3Var.c();
            while (true) {
                ys3Var = this;
                if (ur.a.compareAndSwapObject(ys3Var, a, at3Var, at3VarC) || ur.a.getObjectVolatile(ys3Var, j) != at3Var) {
                    break;
                }
                this = ys3Var;
            }
            this = ys3Var;
        }
    }
}
