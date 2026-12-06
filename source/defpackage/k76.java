package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k76 extends iu0 implements bu4 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(k76.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long q = ur.a.objectFieldOffset(k76.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long o;

    public k76(long j, k76 k76Var, int i) {
        super(k76Var);
        this.o = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.iu0
    public final boolean d() {
        return ur.a.getIntVolatile(this, q) == g() && c() != null;
    }

    public final boolean f() {
        return p.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, lz0 lz0Var);

    public final void i() {
        if (p.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ur.a;
            long j = q;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            k76 k76Var = this;
            if (unsafe.compareAndSwapInt(k76Var, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = k76Var;
        }
    }
}
