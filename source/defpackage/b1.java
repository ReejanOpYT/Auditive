package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1 implements zp3 {
    public static final boolean o = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger p = Logger.getLogger(b1.class.getName());
    public static final kh7 q;
    public static final Object r;
    public volatile Object i;
    public volatile q0 m;
    public volatile z0 n;

    static {
        kh7 v0Var;
        try {
            v0Var = new s0(AtomicReferenceFieldUpdater.newUpdater(z0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(z0.class, z0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(b1.class, z0.class, "n"), AtomicReferenceFieldUpdater.newUpdater(b1.class, q0.class, "m"), AtomicReferenceFieldUpdater.newUpdater(b1.class, Object.class, "i"));
            th = null;
        } catch (Throwable th) {
            th = th;
            v0Var = new v0();
        }
        q = v0Var;
        if (th != null) {
            p.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        r = new Object();
    }

    public static void c(b1 b1Var) {
        q0 q0Var;
        q0 q0Var2;
        q0 q0Var3 = null;
        while (true) {
            z0 z0Var = b1Var.n;
            if (q.j(b1Var, z0Var, z0.c)) {
                while (z0Var != null) {
                    Thread thread = z0Var.a;
                    if (thread != null) {
                        z0Var.a = null;
                        LockSupport.unpark(thread);
                    }
                    z0Var = z0Var.b;
                }
                do {
                    q0Var = b1Var.m;
                } while (!q.h(b1Var, q0Var, q0.d));
                while (true) {
                    q0Var2 = q0Var3;
                    q0Var3 = q0Var;
                    if (q0Var3 == null) {
                        break;
                    }
                    q0Var = q0Var3.c;
                    q0Var3.c = q0Var2;
                }
                while (q0Var2 != null) {
                    q0Var3 = q0Var2.c;
                    Runnable runnable = q0Var2.a;
                    if (runnable instanceof t0) {
                        t0 t0Var = (t0) runnable;
                        b1Var = t0Var.i;
                        if (b1Var.i == t0Var) {
                            if (q.i(b1Var, t0Var, f(t0Var.m))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        d(runnable, q0Var2.b);
                    }
                    q0Var2 = q0Var3;
                }
                return;
            }
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            p.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof l0) {
            Throwable th = ((l0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof o0) {
            throw new ExecutionException(((o0) obj).a);
        }
        if (obj == r) {
            return null;
        }
        return obj;
    }

    public static Object f(zp3 zp3Var) {
        Object obj;
        if (zp3Var instanceof b1) {
            Object obj2 = ((b1) zp3Var).i;
            if (!(obj2 instanceof l0)) {
                return obj2;
            }
            l0 l0Var = (l0) obj2;
            if (l0Var.a) {
                return l0Var.b != null ? new l0(l0Var.b, false) : l0.d;
            }
            return obj2;
        }
        boolean zIsCancelled = zp3Var.isCancelled();
        boolean z = true;
        if ((!o) && zIsCancelled) {
            return l0.d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = zp3Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e) {
                if (zIsCancelled) {
                    return new l0(e, false);
                }
                return new o0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + zp3Var, e));
            } catch (ExecutionException e2) {
                return new o0(e2.getCause());
            } catch (Throwable th2) {
                return new o0(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? r : obj;
    }

    @Override // defpackage.zp3
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        q0 q0Var = this.m;
        q0 q0Var2 = q0.d;
        if (q0Var != q0Var2) {
            q0 q0Var3 = new q0(runnable, executor);
            do {
                q0Var3.c = q0Var;
                if (q.h(this, q0Var, q0Var3)) {
                    return;
                } else {
                    q0Var = this.m;
                }
            } while (q0Var != q0Var2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        l0 l0Var;
        Object obj = this.i;
        if (!(obj == null) && !(obj instanceof t0)) {
            return false;
        }
        if (o) {
            l0Var = new l0(new CancellationException("Future.cancel() was called."), z);
        } else {
            l0Var = z ? l0.c : l0.d;
        }
        boolean z2 = false;
        while (true) {
            if (q.i(this, obj, l0Var)) {
                c(this);
                if (!(obj instanceof t0)) {
                    break;
                }
                zp3 zp3Var = ((t0) obj).m;
                if (!(zp3Var instanceof b1)) {
                    zp3Var.cancel(z);
                    break;
                }
                this = (b1) zp3Var;
                obj = this.i;
                if (!(obj == null) && !(obj instanceof t0)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.i;
                if (!(obj instanceof t0)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String g() {
        Object obj = this.i;
        if (obj instanceof t0) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            zp3 zp3Var = ((t0) obj).m;
            return oj5.o(sb, zp3Var == this ? "this future" : String.valueOf(zp3Var), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        z0 z0Var = z0.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.i;
        if ((obj != null) && (!(obj instanceof t0))) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            z0 z0Var2 = this.n;
            if (z0Var2 != z0Var) {
                z0 z0Var3 = new z0();
                z = true;
                while (true) {
                    kh7 kh7Var = q;
                    kh7Var.H(z0Var3, z0Var2);
                    if (kh7Var.j(this, z0Var2, z0Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(z0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.i;
                            if ((obj2 != null) && (!(obj2 instanceof t0))) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(z0Var3);
                        break;
                    }
                    z0Var2 = this.n;
                    if (z0Var2 == z0Var) {
                    }
                }
            }
            return e(this.i);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.i;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof t0))) {
                return e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbT = gn4.t(j, "Waited ", Stream.ID_UNKNOWN);
        sbT.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbT.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == 0 || nanos2 > 1000) ? z : false;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + Stream.ID_UNKNOWN + lowerCase;
                if (z2) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(Stream.ID_UNKNOWN);
            }
            if (z2) {
                strConcat = gn4.o(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(g21.o(string3, " for ", string));
    }

    public final void h(z0 z0Var) {
        z0Var.a = null;
        while (true) {
            z0 z0Var2 = this.n;
            if (z0Var2 == z0.c) {
                return;
            }
            z0 z0Var3 = null;
            while (z0Var2 != null) {
                z0 z0Var4 = z0Var2.b;
                if (z0Var2.a != null) {
                    z0Var3 = z0Var2;
                } else if (z0Var3 != null) {
                    z0Var3.b = z0Var4;
                    if (z0Var3.a == null) {
                    }
                } else if (!q.j(this, z0Var2, z0Var4)) {
                }
                z0Var2 = z0Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.i instanceof l0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.i;
        return (!(obj instanceof t0)) & (obj != null);
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.i instanceof l0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e) {
                strG = "Exception thrown from implementation: " + e.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        z0 z0Var = z0.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.i;
            if ((obj2 != null) & (!(obj2 instanceof t0))) {
                return e(obj2);
            }
            z0 z0Var2 = this.n;
            if (z0Var2 != z0Var) {
                z0 z0Var3 = new z0();
                do {
                    kh7 kh7Var = q;
                    kh7Var.H(z0Var3, z0Var2);
                    if (kh7Var.j(this, z0Var2, z0Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.i;
                            } else {
                                h(z0Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof t0))));
                        return e(obj);
                    }
                    z0Var2 = this.n;
                } while (z0Var2 != z0Var);
            }
            return e(this.i);
        }
        throw new InterruptedException();
    }
}
