package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xs3 {
    public static final g98 d = new g98((byte) 20);
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public final int a;
    public final int b;
    public final AtomicReferenceArray c;
    private volatile /* synthetic */ Object nextRef = null;
    private volatile /* synthetic */ long stateRef = 0;

    static {
        Unsafe unsafe = ur.a;
        e = unsafe.objectFieldOffset(xs3.class.getDeclaredField("nextRef"));
        f = unsafe.objectFieldOffset(xs3.class.getDeclaredField("stateRef"));
    }

    public xs3(int i) {
        this.a = i;
        int i2 = i - 1;
        this.b = i2;
        this.c = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            ed0.l("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        ed0.l("Check failed.");
        throw null;
    }

    public final int a(h86 h86Var) {
        while (true) {
            long j = this.stateRef;
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) ((1152921503533105152L & j) >> 30);
            int i2 = this.b;
            if (((i + 2) & i2) == (((int) (1073741823 & j)) & i2)) {
                return 1;
            }
            xs3 xs3Var = this;
            if (ur.a.compareAndSwapLong(xs3Var, f, j, (((long) ((i + 1) & 1073741823)) << 30) | ((-1152921503533105153L) & j))) {
                xs3Var.c.set(xs3Var.b & i, h86Var);
                xs3 xs3VarD = xs3Var;
                while ((xs3VarD.stateRef & 1152921504606846976L) != 0) {
                    xs3VarD = xs3VarD.d();
                    AtomicReferenceArray atomicReferenceArray = xs3VarD.c;
                    int i3 = xs3VarD.b & i;
                    Object obj = atomicReferenceArray.get(i3);
                    if ((obj instanceof ws3) && ((ws3) obj).a == i) {
                        atomicReferenceArray.set(i3, h86Var);
                    } else {
                        xs3VarD = null;
                    }
                    if (xs3VarD == null) {
                        return 0;
                    }
                }
                return 0;
            }
            this = xs3Var;
        }
    }

    public final boolean b() {
        while (true) {
            long j = this.stateRef;
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            xs3 xs3Var = this;
            if (ur.a.compareAndSwapLong(xs3Var, f, j, j | 2305843009213693952L)) {
                return true;
            }
            this = xs3Var;
        }
    }

    public final boolean c() {
        long j = this.stateRef;
        return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
    }

    public final xs3 d() {
        xs3 xs3Var;
        long j;
        Unsafe unsafe;
        long j2;
        while (true) {
            long j3 = this.stateRef;
            if ((j3 & 1152921504606846976L) != 0) {
                xs3Var = this;
                j = j3;
                break;
            }
            j = j3 | 1152921504606846976L;
            xs3Var = this;
            if (ur.a.compareAndSwapLong(xs3Var, f, j3, j)) {
                break;
            }
            this = xs3Var;
        }
        while (true) {
            xs3 xs3Var2 = (xs3) xs3Var.nextRef;
            if (xs3Var2 != null) {
                return xs3Var2;
            }
            xs3 xs3Var3 = new xs3(xs3Var.a * 2);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = xs3Var.b;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                AtomicReferenceArray atomicReferenceArray = xs3Var3.c;
                int i5 = xs3Var3.b & i;
                Object ws3Var = xs3Var.c.get(i4);
                if (ws3Var == null) {
                    ws3Var = new ws3(i);
                }
                atomicReferenceArray.set(i5, ws3Var);
                i++;
            }
            xs3Var3.stateRef = (-1152921504606846977L) & j;
            do {
                unsafe = ur.a;
                j2 = e;
                if (unsafe.compareAndSwapObject(xs3Var, j2, (Object) null, xs3Var3)) {
                    break;
                }
            } while (unsafe.getObjectVolatile(xs3Var, j2) == null);
        }
    }

    public final Object e() {
        Object obj;
        xs3 xs3VarD = this;
        long j = xs3VarD.stateRef;
        if ((j & 1152921504606846976L) != 0) {
            return d;
        }
        int i = (int) (j & 1073741823);
        int i2 = xs3VarD.b;
        int i3 = ((int) ((1152921503533105152L & j) >> 30)) & i2;
        int i4 = i2 & i;
        if (i3 == i4 || (obj = xs3VarD.c.get(i4)) == null || (obj instanceof ws3)) {
            return null;
        }
        long j2 = (i + 1) & 1073741823;
        if (ur.a.compareAndSwapLong(xs3VarD, f, j, (j & (-1073741824)) | j2)) {
            xs3VarD.c.set(xs3VarD.b & i, null);
            return obj;
        }
        while (true) {
            long j3 = xs3VarD.stateRef;
            int i5 = (int) (j3 & 1073741823);
            if (i5 != i) {
                ed0.l("This queue can have only one consumer");
                return null;
            }
            if ((j3 & 1152921504606846976L) != 0) {
                xs3VarD = xs3VarD.d();
            } else {
                xs3 xs3Var = xs3VarD;
                if (ur.a.compareAndSwapLong(xs3Var, f, j3, (j3 & (-1073741824)) | j2)) {
                    xs3Var.c.set(i5 & xs3Var.b, null);
                    xs3VarD = null;
                } else {
                    xs3VarD = xs3Var;
                }
            }
            if (xs3VarD == null) {
                return obj;
            }
        }
    }
}
