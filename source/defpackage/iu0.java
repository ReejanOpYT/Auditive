package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iu0 {
    public static final /* synthetic */ long i;
    public static final /* synthetic */ long m;
    public static final /* synthetic */ int n = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = ur.a;
        i = unsafe.objectFieldOffset(iu0.class.getDeclaredField("_next$volatile"));
        m = unsafe.objectFieldOffset(iu0.class.getDeclaredField("_prev$volatile"));
    }

    public iu0(k76 k76Var) {
        this._prev$volatile = k76Var;
    }

    public final void b() {
        ur.a.putObjectVolatile(this, m, (Object) null);
    }

    public final iu0 c() {
        Object objectVolatile = ur.a.getObjectVolatile(this, i);
        if (objectVolatile == u14.L) {
            return null;
        }
        return (iu0) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        iu0 iu0Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ur.a;
            long j = m;
            iu0 iu0Var2 = (iu0) unsafe2.getObjectVolatile(this, j);
            while (iu0Var2 != null && iu0Var2.d()) {
                iu0Var2 = (iu0) ur.a.getObjectVolatile(iu0Var2, j);
            }
            iu0 iu0VarC = c();
            iu0VarC.getClass();
            do {
                iu0Var = iu0VarC;
                if (!iu0Var.d()) {
                    break;
                } else {
                    iu0VarC = iu0Var.c();
                }
            } while (iu0VarC != null);
            while (true) {
                Object objectVolatile = ur.a.getObjectVolatile(iu0Var, j);
                iu0 iu0Var3 = ((iu0) objectVolatile) == null ? null : iu0Var2;
                while (true) {
                    unsafe = ur.a;
                    if (unsafe.compareAndSwapObject(iu0Var, m, objectVolatile, iu0Var3)) {
                        break;
                    } else if (unsafe.getObjectVolatile(iu0Var, j) != objectVolatile) {
                    }
                }
            }
            if (iu0Var2 != null) {
                unsafe.putObjectVolatile(iu0Var2, i, iu0Var);
            }
            if (!iu0Var.d() || iu0Var.c() == null) {
                if (iu0Var2 == null || !iu0Var2.d()) {
                    return;
                }
            }
        }
    }
}
