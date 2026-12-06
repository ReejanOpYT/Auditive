package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ts3 {
    public static final /* synthetic */ long i;
    public static final /* synthetic */ long m;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ur.a;
        i = unsafe.objectFieldOffset(ts3.class.getDeclaredField("_next$volatile"));
        m = unsafe.objectFieldOffset(ts3.class.getDeclaredField("_prev$volatile"));
        n = unsafe.objectFieldOffset(ts3.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean d(ts3 ts3Var, int i2) {
        ts3 ts3Var2;
        ts3 ts3Var3;
        while (true) {
            ts3 ts3VarJ = this.j();
            if (ts3VarJ instanceof hp3) {
                return (((hp3) ts3VarJ).o & i2) == 0 && ts3VarJ.d(ts3Var, i2);
            }
            Unsafe unsafe = ur.a;
            unsafe.putObjectVolatile(ts3Var, m, ts3VarJ);
            long j = i;
            unsafe.putObjectVolatile(ts3Var, j, this);
            while (true) {
                Unsafe unsafe2 = ur.a;
                ts3Var2 = this;
                ts3Var3 = ts3Var;
                if (unsafe2.compareAndSwapObject(ts3VarJ, i, ts3Var2, ts3Var3)) {
                    ts3Var3.g(ts3Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(ts3VarJ, j) != ts3Var2) {
                    break;
                }
                this = ts3Var2;
                ts3Var = ts3Var3;
            }
            this = ts3Var2;
            ts3Var = ts3Var3;
        }
    }

    public final ts3 f() {
        while (true) {
            Unsafe unsafe = ur.a;
            long j = m;
            ts3 ts3Var = (ts3) unsafe.getObjectVolatile(this, j);
            ts3 ts3Var2 = null;
            ts3 ts3Var3 = ts3Var;
            while (true) {
                if (ts3Var3 == null) {
                    cr4.a();
                    return null;
                }
                Unsafe unsafe2 = ur.a;
                long j2 = i;
                Object objectVolatile = unsafe2.getObjectVolatile(ts3Var3, j2);
                if (objectVolatile == this) {
                    if (ts3Var != ts3Var3) {
                        while (true) {
                            Unsafe unsafe3 = ur.a;
                            ts3 ts3Var4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(ts3Var4, m, ts3Var, ts3Var3);
                            ts3 ts3Var5 = ts3Var;
                            this = ts3Var4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != ts3Var5) {
                                    break;
                                }
                                this = this;
                                ts3Var = ts3Var5;
                            }
                        }
                    }
                    return ts3Var3;
                }
                ts3Var = ts3Var;
                this = this;
                if (this.k()) {
                    return null;
                }
                if (!(objectVolatile instanceof vu5)) {
                    objectVolatile.getClass();
                    ts3Var2 = ts3Var3;
                    ts3Var3 = (ts3) objectVolatile;
                } else if (ts3Var2 != null) {
                    ts3 ts3Var6 = ((vu5) objectVolatile).a;
                    while (true) {
                        ts3 ts3Var7 = ts3Var3;
                        Unsafe unsafe4 = ur.a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(ts3Var2, i, ts3Var7, ts3Var6);
                        ts3Var3 = ts3Var7;
                        if (zCompareAndSwapObject2) {
                            ts3Var3 = ts3Var2;
                            ts3Var2 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(ts3Var2, j2) != ts3Var3) {
                            break;
                        }
                    }
                } else {
                    if (ts3Var3 == null) {
                        cr4.a();
                        return null;
                    }
                    ts3Var3 = (ts3) unsafe2.getObjectVolatile(ts3Var3, j);
                }
            }
            this = this;
        }
    }

    public final void g(ts3 ts3Var) {
        ts3 ts3Var2;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = m;
            ts3 ts3Var3 = (ts3) unsafe.getObjectVolatile(ts3Var, j);
            if (this.h() != ts3Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ur.a;
                ts3Var2 = this;
                ts3 ts3Var4 = ts3Var;
                if (unsafe2.compareAndSwapObject(ts3Var4, m, ts3Var3, ts3Var2)) {
                    if (ts3Var2.k()) {
                        ts3Var4.f();
                        return;
                    }
                    return;
                } else {
                    ts3Var = ts3Var4;
                    if (unsafe2.getObjectVolatile(ts3Var4, j) != ts3Var3) {
                        break;
                    } else {
                        this = ts3Var2;
                    }
                }
            }
            this = ts3Var2;
        }
    }

    public final Object h() {
        return ur.a.getObjectVolatile(this, i);
    }

    public final ts3 i() {
        Object objH = h();
        vu5 vu5Var = objH instanceof vu5 ? (vu5) objH : null;
        if (vu5Var != null) {
            return vu5Var.a;
        }
        objH.getClass();
        return (ts3) objH;
    }

    public final ts3 j() {
        ts3 ts3VarF = f();
        if (ts3VarF != null) {
            return ts3VarF;
        }
        Unsafe unsafe = ur.a;
        long j = m;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            ts3 ts3Var = (ts3) objectVolatile;
            if (!ts3Var.k()) {
                return ts3Var;
            }
            objectVolatile = ur.a.getObjectVolatile(ts3Var, j);
        }
    }

    public boolean k() {
        return h() instanceof vu5;
    }

    public String toString() {
        return new jk3(this, f18.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1, (byte) 2) + '@' + f18.t(this);
    }
}
