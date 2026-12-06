package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class at3 {
    public static final oh1 e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        Unsafe unsafe = ur.a;
        f = unsafe.objectFieldOffset(at3.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(at3.class.getDeclaredField("_state$volatile"));
        e = new oh1((byte) 8, "REMOVE_FROZEN", false);
    }

    public at3(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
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

    public final int a(Object obj) {
        at3 at3Var = this;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(at3Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (2305843009213693952L & longVolatile) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = at3Var.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = at3Var.b;
            AtomicReferenceArray atomicReferenceArray = at3Var.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(at3Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    at3 at3VarC = this;
                    while ((ur.a.getLongVolatile(at3VarC, j) & 1152921504606846976L) != 0) {
                        at3VarC = at3VarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = at3VarC.d;
                        int i4 = at3VarC.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof zs3) && ((zs3) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            at3VarC = null;
                        }
                        if (at3VarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                at3Var = this;
            } else {
                int i5 = at3Var.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = ur.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            at3 at3Var = this;
            if (ur.a.compareAndSwapLong(at3Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = at3Var;
        }
    }

    public final at3 c() {
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Unsafe unsafe2;
        do {
            unsafe = ur.a;
            j = g;
            longVolatile = unsafe.getLongVolatile(this, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j2 = longVolatile;
                break;
            }
            j2 = 1152921504606846976L | longVolatile;
        } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        while (true) {
            Unsafe unsafe3 = ur.a;
            long j3 = f;
            at3 at3Var = (at3) unsafe3.getObjectVolatile(this, j3);
            if (at3Var != null) {
                return at3Var;
            }
            at3 at3Var2 = new at3(this.a * 2, this.b);
            int i = (int) (1073741823 & j2);
            int i2 = (int) ((1152921503533105152L & j2) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object zs3Var = this.d.get(i4);
                if (zs3Var == null) {
                    zs3Var = new zs3(i);
                }
                at3Var2.d.set(at3Var2.c & i, zs3Var);
                i++;
            }
            ur.a.putLongVolatile(at3Var2, g, j2 & (-1152921504606846977L));
            do {
                unsafe2 = ur.a;
                if (unsafe2.compareAndSwapObject(this, f, (Object) null, at3Var2)) {
                    break;
                }
            } while (unsafe2.getObjectVolatile(this, j3) == null);
        }
    }

    public final Object d() {
        at3 at3VarC = this;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(at3VarC, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                return e;
            }
            int i = (int) (longVolatile & 1073741823);
            int i2 = at3VarC.c;
            int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 != i4) {
                AtomicReferenceArray atomicReferenceArray = at3VarC.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = at3VarC.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof zs3)) {
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(at3VarC, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    at3VarC = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = ur.a;
                            long j3 = g;
                            long longVolatile2 = unsafe2.getLongVolatile(at3VarC, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                at3VarC = at3VarC.c();
                            } else {
                                if (unsafe2.compareAndSwapLong(at3VarC, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    at3VarC.d.set(at3VarC.c & i5, null);
                                    at3VarC = null;
                                } else {
                                    continue;
                                }
                            }
                            if (at3VarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
