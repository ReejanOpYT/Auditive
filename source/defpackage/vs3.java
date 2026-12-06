package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vs3 {
    public static final /* synthetic */ long a = ur.a.objectFieldOffset(vs3.class.getDeclaredField("curRef"));
    private volatile /* synthetic */ Object curRef = new xs3(8);

    public final boolean a(h86 h86Var) {
        vs3 vs3Var;
        while (true) {
            xs3 xs3Var = (xs3) this.curRef;
            int iA = xs3Var.a(h86Var);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                xs3 xs3VarD = xs3Var.d();
                while (true) {
                    Unsafe unsafe = ur.a;
                    long j = a;
                    vs3Var = this;
                    if (unsafe.compareAndSwapObject(vs3Var, j, xs3Var, xs3VarD) || unsafe.getObjectVolatile(vs3Var, j) != xs3Var) {
                        break;
                    }
                    this = vs3Var;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                vs3Var = this;
            }
            this = vs3Var;
        }
    }

    public final void b() {
        vs3 vs3Var;
        while (true) {
            xs3 xs3Var = (xs3) this.curRef;
            if (xs3Var.b()) {
                return;
            }
            xs3 xs3VarD = xs3Var.d();
            while (true) {
                Unsafe unsafe = ur.a;
                long j = a;
                vs3Var = this;
                if (unsafe.compareAndSwapObject(vs3Var, j, xs3Var, xs3VarD) || unsafe.getObjectVolatile(vs3Var, j) != xs3Var) {
                    break;
                } else {
                    this = vs3Var;
                }
            }
            this = vs3Var;
        }
    }

    public final boolean c() {
        return ((xs3) this.curRef).c();
    }

    public final Object d() {
        vs3 vs3Var;
        while (true) {
            xs3 xs3Var = (xs3) this.curRef;
            Object objE = xs3Var.e();
            if (objE != xs3.d) {
                return objE;
            }
            xs3 xs3VarD = xs3Var.d();
            while (true) {
                Unsafe unsafe = ur.a;
                long j = a;
                vs3Var = this;
                if (unsafe.compareAndSwapObject(vs3Var, j, xs3Var, xs3VarD) || unsafe.getObjectVolatile(vs3Var, j) != xs3Var) {
                    break;
                }
                this = vs3Var;
            }
            this = vs3Var;
        }
    }
}
