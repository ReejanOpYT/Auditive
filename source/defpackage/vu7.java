package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.mozilla.javascript.Token;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vu7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(Token.CASE);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = ur.a;
        f = unsafe.objectFieldOffset(vu7.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(vu7.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(vu7.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(vu7.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(vu7.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(vu7.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final l27 a(l27 l27Var) {
        if (b() == 127) {
            return l27Var;
        }
        if (l27Var.m) {
            c.incrementAndGet(this);
        }
        int intVolatile = ur.a.getIntVolatile(this, g) & Token.SWITCH;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, l27Var);
                b.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return ur.a.getIntVolatile(this, g) - ur.a.getIntVolatile(this, e);
    }

    public final l27 c() {
        l27 l27Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & Token.SWITCH;
            vu7 vu7Var = this;
            if (unsafe.compareAndSwapInt(vu7Var, j, intVolatile, intVolatile + 1) && (l27Var = (l27) vu7Var.a.getAndSet(i, null)) != null) {
                if (l27Var.m) {
                    c.decrementAndGet(vu7Var);
                }
                return l27Var;
            }
            this = vu7Var;
        }
    }

    public final l27 d(int i, boolean z) {
        int i2 = i & Token.SWITCH;
        AtomicReferenceArray atomicReferenceArray = this.a;
        l27 l27Var = (l27) atomicReferenceArray.get(i2);
        if (l27Var != null && l27Var.m == z) {
            while (!atomicReferenceArray.compareAndSet(i2, l27Var, null)) {
                if (atomicReferenceArray.get(i2) != l27Var) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return l27Var;
        }
        return null;
    }
}
