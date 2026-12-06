package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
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
public abstract class q2 implements zp3 {
    public static final boolean o = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger p = Logger.getLogger(q2.class.getName());
    public static final oe q;
    public static final Object r;
    public volatile Object i;
    public volatile m2 m;
    public volatile p2 n;

    static {
        oe o2Var;
        try {
            o2Var = new n2(AtomicReferenceFieldUpdater.newUpdater(p2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(p2.class, p2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(q2.class, p2.class, "n"), AtomicReferenceFieldUpdater.newUpdater(q2.class, m2.class, "m"), AtomicReferenceFieldUpdater.newUpdater(q2.class, Object.class, "i"));
            th = null;
        } catch (Throwable th) {
            th = th;
            o2Var = new o2();
        }
        q = o2Var;
        if (th != null) {
            p.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        r = new Object();
    }

    public static void c(q2 q2Var) {
        p2 p2Var;
        m2 m2Var;
        m2 m2Var2;
        m2 m2Var3;
        do {
            p2Var = q2Var.n;
        } while (!q.m(q2Var, p2Var, p2.c));
        while (true) {
            m2Var = null;
            if (p2Var == null) {
                break;
            }
            Thread thread = p2Var.a;
            if (thread != null) {
                p2Var.a = null;
                LockSupport.unpark(thread);
            }
            p2Var = p2Var.b;
        }
        do {
            m2Var2 = q2Var.m;
        } while (!q.k(q2Var, m2Var2, m2.d));
        while (true) {
            m2Var3 = m2Var;
            m2Var = m2Var2;
            if (m2Var == null) {
                break;
            }
            m2Var2 = m2Var.c;
            m2Var.c = m2Var3;
        }
        while (m2Var3 != null) {
            m2 m2Var4 = m2Var3.c;
            d(m2Var3.a, m2Var3.b);
            m2Var3 = m2Var4;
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
        if (obj instanceof k2) {
            Throwable th = ((k2) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof l2) {
            throw new ExecutionException((Throwable) null);
        }
        if (obj == r) {
            return null;
        }
        return obj;
    }

    public static Object f(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // defpackage.zp3
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        m2 m2Var = this.m;
        m2 m2Var2 = m2.d;
        if (m2Var != m2Var2) {
            m2 m2Var3 = new m2(runnable, executor);
            do {
                m2Var3.c = m2Var;
                if (q.k(this, m2Var, m2Var3)) {
                    return;
                } else {
                    m2Var = this.m;
                }
            } while (m2Var != m2Var2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objF == this ? "this future" : String.valueOf(objF));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        k2 k2Var;
        Object obj = this.i;
        if (obj != null) {
            return false;
        }
        if (o) {
            k2Var = new k2(new CancellationException("Future.cancel() was called."), z);
        } else {
            k2Var = z ? k2.b : k2.c;
        }
        if (!q.l(this, obj, k2Var)) {
            return false;
        }
        c(this);
        return true;
    }

    public final void g(p2 p2Var) {
        p2Var.a = null;
        while (true) {
            p2 p2Var2 = this.n;
            if (p2Var2 == p2.c) {
                return;
            }
            p2 p2Var3 = null;
            while (p2Var2 != null) {
                p2 p2Var4 = p2Var2.b;
                if (p2Var2.a != null) {
                    p2Var3 = p2Var2;
                } else if (p2Var3 != null) {
                    p2Var3.b = p2Var4;
                    if (p2Var3.a == null) {
                    }
                } else if (!q.m(this, p2Var2, p2Var4)) {
                }
                p2Var2 = p2Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        p2 p2Var = p2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.i;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            p2 p2Var2 = this.n;
            if (p2Var2 != p2Var) {
                p2 p2Var3 = new p2();
                while (true) {
                    oe oeVar = q;
                    oeVar.H(p2Var3, p2Var2);
                    if (oeVar.m(this, p2Var2, p2Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(p2Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.i;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(p2Var3);
                        break;
                    }
                    p2Var2 = this.n;
                    if (p2Var2 == p2Var) {
                    }
                }
            }
            return e(this.i);
        }
        while (nanos > 0) {
            Object obj3 = this.i;
            if (obj3 != null) {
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
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + Stream.ID_UNKNOWN + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(Stream.ID_UNKNOWN);
            }
            if (z) {
                strConcat = gn4.o(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(g21.o(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.i instanceof k2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.i != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.i instanceof k2) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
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
        p2 p2Var = p2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.i;
            if (obj2 != null) {
                return e(obj2);
            }
            p2 p2Var2 = this.n;
            if (p2Var2 != p2Var) {
                p2 p2Var3 = new p2();
                do {
                    oe oeVar = q;
                    oeVar.H(p2Var3, p2Var2);
                    if (oeVar.m(this, p2Var2, p2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.i;
                            } else {
                                g(p2Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    p2Var2 = this.n;
                } while (p2Var2 != p2Var);
            }
            return e(this.i);
        }
        throw new InterruptedException();
    }
}
