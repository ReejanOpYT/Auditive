package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j71 extends hw1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final j71 v;
    public static final long w;

    static {
        Long l;
        j71 j71Var = new j71();
        v = j71Var;
        j71Var.k0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        w = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // defpackage.hb1
    public final fh1 A(long j, Runnable runnable, lz0 lz0Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return rt4.i;
        }
        long jNanoTime = System.nanoTime();
        ew1 ew1Var = new ew1(runnable, j2 + jNanoTime);
        t0(jNanoTime, ew1Var);
        return ew1Var;
    }

    @Override // defpackage.hw1
    public final void n0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.n0(runnable);
    }

    @Override // defpackage.hw1
    public final Thread q0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(v.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t87.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    u0();
                    if (r0()) {
                        return;
                    }
                    q0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jL0 = l0();
                    if (jL0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = w + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            u0();
                            if (r0()) {
                                return;
                            }
                            q0();
                            return;
                        }
                        if (jL0 > j2) {
                            jL0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jL0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            u0();
                            if (r0()) {
                                return;
                            }
                            q0();
                            return;
                        }
                        LockSupport.parkNanos(this, jL0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            u0();
            if (!r0()) {
                q0();
            }
            throw th;
        }
    }

    @Override // defpackage.hw1
    public final void s0(long j, fw1 fw1Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.hw1, defpackage.cw1
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.nz0
    public final String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void u0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = ur.a;
            unsafe.putObjectVolatile(this, hw1.t, (Object) null);
            unsafe.putObjectVolatile(this, hw1.r, (Object) null);
            notifyAll();
        }
    }
}
