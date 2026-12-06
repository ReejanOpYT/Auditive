package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rz0 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater t = AtomicIntegerFieldUpdater.newUpdater(rz0.class, "workerCtl$volatile");
    public static final /* synthetic */ long u = ur.a.objectFieldOffset(rz0.class.getDeclaredField("workerCtl$volatile"));
    public final vu7 i;
    private volatile int indexInArray;
    public final at5 m;
    public sz0 n;
    private volatile Object nextParkedWorker;
    public long o;
    public long p;
    public int q;
    public boolean r;
    public final /* synthetic */ tz0 s;
    private volatile /* synthetic */ int workerCtl$volatile;

    public rz0(tz0 tz0Var, int i) {
        this.s = tz0Var;
        setDaemon(true);
        setContextClassLoader(tz0.class.getClassLoader());
        this.i = new vu7();
        this.m = new at5();
        this.n = sz0.o;
        this.nextParkedWorker = tz0.v;
        int iNanoTime = (int) System.nanoTime();
        this.q = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final l27 a(boolean z) {
        l27 l27VarE;
        l27 l27VarE2;
        long j;
        Unsafe unsafe;
        sz0 sz0Var = this.n;
        tz0 tz0Var = this.s;
        l27 l27Var = null;
        vu7 vu7Var = this.i;
        sz0 sz0Var2 = sz0.i;
        if (sz0Var != sz0Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = tz0.t;
            do {
                j = atomicLongFieldUpdater.get(tz0Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    vu7Var.getClass();
                    long j2 = vu7.f;
                    loop1: while (true) {
                        Unsafe unsafe2 = ur.a;
                        l27 l27Var2 = (l27) unsafe2.getObjectVolatile(vu7Var, j2);
                        if (l27Var2 == null || !l27Var2.m) {
                            int intVolatile = unsafe2.getIntVolatile(vu7Var, vu7.e);
                            int intVolatile2 = unsafe2.getIntVolatile(vu7Var, vu7.g);
                            while (intVolatile != intVolatile2 && ur.a.getIntVolatile(vu7Var, vu7.d) != 0) {
                                intVolatile2--;
                                l27 l27VarD = vu7Var.d(intVolatile2, true);
                                if (l27VarD != null) {
                                    l27Var = l27VarD;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            unsafe = ur.a;
                            if (unsafe.compareAndSwapObject(vu7Var, vu7.f, l27Var2, (Object) null)) {
                                l27Var = l27Var2;
                                break loop1;
                            }
                        } while (unsafe.getObjectVolatile(vu7Var, j2) == l27Var2);
                    }
                    if (l27Var != null) {
                        return l27Var;
                    }
                    l27 l27Var3 = (l27) tz0Var.q.d();
                    return l27Var3 == null ? i(1) : l27Var3;
                }
            } while (!tz0.t.compareAndSet(tz0Var, j, j - 4398046511104L));
            this.n = sz0Var2;
        }
        if (z) {
            boolean z2 = d(tz0Var.i * 2) == 0;
            if (z2 && (l27VarE2 = e()) != null) {
                return l27VarE2;
            }
            vu7Var.getClass();
            l27 l27VarC = (l27) ur.a.getAndSetObject(vu7Var, vu7.f, (Object) null);
            if (l27VarC == null) {
                l27VarC = vu7Var.c();
            }
            if (l27VarC != null) {
                return l27VarC;
            }
            if (!z2 && (l27VarE = e()) != null) {
                return l27VarE;
            }
        } else {
            l27 l27VarE3 = e();
            if (l27VarE3 != null) {
                return l27VarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.q;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.q = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final l27 e() {
        int iD = d(2);
        tz0 tz0Var = this.s;
        wm2 wm2Var = tz0Var.q;
        wm2 wm2Var2 = tz0Var.p;
        if (iD == 0) {
            l27 l27Var = (l27) wm2Var2.d();
            return l27Var != null ? l27Var : (l27) wm2Var.d();
        }
        l27 l27Var2 = (l27) wm2Var.d();
        return l27Var2 != null ? l27Var2 : (l27) wm2Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.s.o);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(sz0 sz0Var) {
        sz0 sz0Var2 = this.n;
        boolean z = sz0Var2 == sz0.i;
        if (z) {
            tz0.t.addAndGet(this.s, 4398046511104L);
        }
        if (sz0Var2 != sz0Var) {
            this.n = sz0Var;
        }
        return z;
    }

    public final l27 i(int i) {
        int i2;
        long j;
        l27 l27VarC;
        long j2;
        long j3;
        Unsafe unsafe;
        AtomicLongFieldUpdater atomicLongFieldUpdater = tz0.t;
        tz0 tz0Var = this.s;
        int i3 = (int) (atomicLongFieldUpdater.get(tz0Var) & 2097151);
        l27 l27Var = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            rz0 rz0Var = (rz0) tz0Var.r.b(iD);
            if (rz0Var == null || rz0Var == this) {
                i2 = i3;
            } else {
                vu7 vu7Var = rz0Var.i;
                vu7Var.getClass();
                if (i != 3) {
                    boolean z = i == 1;
                    Unsafe unsafe2 = ur.a;
                    j = 0;
                    int intVolatile = unsafe2.getIntVolatile(vu7Var, vu7.e);
                    int intVolatile2 = unsafe2.getIntVolatile(vu7Var, vu7.g);
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i3;
                                if (ur.a.getIntVolatile(vu7Var, vu7.d) == 0) {
                                }
                            } else {
                                i2 = i3;
                            }
                            int i5 = intVolatile + 1;
                            l27 l27VarD = vu7Var.d(intVolatile, z);
                            if (l27VarD != null) {
                                l27VarC = l27VarD;
                                break;
                            }
                            intVolatile = i5;
                            i3 = i2;
                        } else {
                            i2 = i3;
                        }
                        l27VarC = l27Var;
                        break;
                    }
                } else {
                    l27VarC = vu7Var.c();
                    i2 = i3;
                    j = 0;
                }
                at5 at5Var = this.m;
                if (l27VarC == null) {
                    j2 = -1;
                    long j4 = vu7.f;
                    while (true) {
                        l27 l27Var2 = (l27) ur.a.getObjectVolatile(vu7Var, j4);
                        if (l27Var2 != null) {
                            if (((l27Var2.m ? 1 : 2) & i) != 0) {
                                t27.f.getClass();
                                vu7 vu7Var2 = vu7Var;
                                long jNanoTime = System.nanoTime() - l27Var2.i;
                                long j5 = t27.b;
                                if (jNanoTime < j5) {
                                    j3 = j5 - jNanoTime;
                                    break;
                                }
                                do {
                                    unsafe = ur.a;
                                    if (unsafe.compareAndSwapObject(vu7Var2, vu7.f, l27Var2, (Object) null)) {
                                        at5Var.i = l27Var2;
                                        j3 = -1;
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(vu7Var2, j4) == l27Var2);
                                vu7Var = vu7Var2;
                            }
                        }
                        j3 = -2;
                        break;
                    }
                } else {
                    at5Var.i = l27VarC;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    l27 l27Var3 = (l27) at5Var.i;
                    at5Var.i = null;
                    return l27Var3;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i4++;
            i3 = i2;
            l27Var = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.p = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (tz0.u.get(this.s) != 1) {
                    sz0 sz0Var = this.n;
                    sz0 sz0Var2 = sz0.p;
                    if (sz0Var == sz0Var2) {
                        break loop0;
                    }
                    l27 l27VarA = a(this.r);
                    if (l27VarA != null) {
                        this.p = 0L;
                        tz0 tz0Var = this.s;
                        this.o = 0L;
                        if (this.n == sz0.n) {
                            this.n = sz0.m;
                        }
                        if (!l27VarA.m) {
                            try {
                                l27VarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(sz0.m) && !tz0Var.r() && !tz0Var.n(tz0.t.get(tz0Var))) {
                            tz0Var.r();
                        }
                        try {
                            l27VarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        tz0.t.addAndGet(tz0Var, -2097152L);
                        if (this.n == sz0Var2) {
                            break;
                        }
                        this.n = sz0.o;
                        break;
                    }
                    this.r = false;
                    if (this.p == 0) {
                        Object obj = this.nextParkedWorker;
                        oh1 oh1Var = tz0.v;
                        if (obj != oh1Var) {
                            int i = -1;
                            ur.a.putIntVolatile(this, u, -1);
                            while (this.nextParkedWorker != tz0.v) {
                                Unsafe unsafe = ur.a;
                                long j = u;
                                if (unsafe.getIntVolatile(this, j) != i) {
                                    break;
                                }
                                tz0 tz0Var2 = this.s;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = tz0.u;
                                if (atomicIntegerFieldUpdater.get(tz0Var2) == 1) {
                                    break;
                                }
                                sz0 sz0Var3 = this.n;
                                sz0 sz0Var4 = sz0.p;
                                if (sz0Var3 == sz0Var4) {
                                    break;
                                }
                                h(sz0.n);
                                Thread.interrupted();
                                if (this.o == 0) {
                                    this.o = System.nanoTime() + this.s.n;
                                }
                                LockSupport.parkNanos(this.s.n);
                                if (System.nanoTime() - this.o >= 0) {
                                    this.o = 0L;
                                    tz0 tz0Var3 = this.s;
                                    synchronized (tz0Var3.r) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater.get(tz0Var3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = tz0.t;
                                                if (((int) (atomicLongFieldUpdater.get(tz0Var3) & 2097151)) > tz0Var3.i && unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                    int i2 = this.indexInArray;
                                                    f(0);
                                                    tz0Var3.j(this, i2, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(tz0Var3) & 2097151);
                                                    if (andDecrement != i2) {
                                                        Object objB = tz0Var3.r.b(andDecrement);
                                                        objB.getClass();
                                                        rz0 rz0Var = (rz0) objB;
                                                        tz0Var3.r.c(i2, rz0Var);
                                                        rz0Var.f(i2);
                                                        tz0Var3.j(rz0Var, andDecrement, i2);
                                                    }
                                                    tz0Var3.r.c(andDecrement, null);
                                                    this.n = sz0Var4;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                                i = -1;
                            }
                        } else {
                            tz0 tz0Var4 = this.s;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = tz0.s;
                            if (this.nextParkedWorker == oh1Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(tz0Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = tz0Var4.r.b((int) (j2 & 2097151));
                                    tz0 tz0Var5 = tz0Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (atomicLongFieldUpdater3.compareAndSet(tz0Var5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i3))) {
                                        break;
                                    }
                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                    tz0Var4 = tz0Var5;
                                }
                            }
                        }
                    } else {
                        if (z) {
                            h(sz0.n);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.p);
                            this.p = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(sz0.p);
    }
}
