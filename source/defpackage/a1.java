package defpackage;

import java.util.Locale;
import java.util.Objects;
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
public abstract class a1 implements zp3 {
    public static final boolean o;
    public static final Logger p;
    public static final m35 q;
    public static final Object r;
    public volatile Object i;
    public volatile p0 m;
    public volatile y0 n;

    static {
        boolean z;
        Throwable th;
        m35 u0Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        o = z;
        p = Logger.getLogger(a1.class.getName());
        Throwable th2 = null;
        try {
            u0Var = new x0();
            th = null;
        } catch (Throwable th3) {
            th = th3;
            try {
                u0Var = new r0(AtomicReferenceFieldUpdater.newUpdater(y0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(y0.class, y0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a1.class, y0.class, "n"), AtomicReferenceFieldUpdater.newUpdater(a1.class, p0.class, "m"), AtomicReferenceFieldUpdater.newUpdater(a1.class, Object.class, "i"));
            } catch (Throwable th4) {
                th2 = th4;
                u0Var = new u0();
            }
        }
        q = u0Var;
        if (th2 != null) {
            Logger logger = p;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", th);
            logger.log(level, "SafeAtomicHelper is broken!", th2);
        }
        r = new Object();
    }

    public static void d(a1 a1Var) {
        for (y0 y0VarQ = q.q(a1Var); y0VarQ != null; y0VarQ = y0VarQ.b) {
            Thread thread = y0VarQ.a;
            if (thread != null) {
                y0VarQ.a = null;
                LockSupport.unpark(thread);
            }
        }
        p0 p0VarP = q.p(a1Var);
        p0 p0Var = null;
        while (p0VarP != null) {
            p0 p0Var2 = p0VarP.c;
            p0VarP.c = p0Var;
            p0Var = p0VarP;
            p0VarP = p0Var2;
        }
        while (p0Var != null) {
            p0 p0Var3 = p0Var.c;
            Runnable runnable = p0Var.a;
            Objects.requireNonNull(runnable);
            Executor executor = p0Var.b;
            Objects.requireNonNull(executor);
            e(runnable, executor);
            p0Var = p0Var3;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 57);
            sb.append("RuntimeException while executing runnable ");
            sb.append(strValueOf);
            sb.append(" with executor ");
            sb.append(strValueOf2);
            p.log(level, sb.toString(), (Throwable) e);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof k0) {
            Throwable th = ((k0) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof n0) {
            throw new ExecutionException(((n0) obj).a);
        }
        if (obj == r) {
            return null;
        }
        return obj;
    }

    public static Object g(a1 a1Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = a1Var.get();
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
    public void a(Runnable runnable, Executor executor) {
        p0 p0Var;
        p0 p0Var2 = p0.d;
        pd1.t(executor, "Executor was null.");
        if (!isDone() && (p0Var = this.m) != p0Var2) {
            p0 p0Var3 = new p0(runnable, executor);
            do {
                p0Var3.c = p0Var;
                if (q.h(this, p0Var, p0Var3)) {
                    return;
                } else {
                    p0Var = this.m;
                }
            } while (p0Var != p0Var2);
        }
        e(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object objG = g(this);
            sb.append("SUCCESS, result=[");
            c(sb, objG);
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

    public final void c(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        k0 k0Var;
        Object obj = this.i;
        if (obj != null) {
            return false;
        }
        if (o) {
            k0Var = new k0(new CancellationException("Future.cancel() was called."), z);
        } else {
            k0Var = z ? k0.b : k0.c;
            Objects.requireNonNull(k0Var);
        }
        if (!q.i(this, obj, k0Var)) {
            return false;
        }
        d(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        y0 y0Var = y0.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.i;
        if (obj != null) {
            return f(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            y0 y0Var2 = this.n;
            if (y0Var2 != y0Var) {
                y0 y0Var3 = new y0();
                while (true) {
                    m35 m35Var = q;
                    m35Var.C(y0Var3, y0Var2);
                    if (m35Var.j(this, y0Var2, y0Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(y0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.i;
                            if (obj2 != null) {
                                return f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(y0Var3);
                        break;
                    }
                    long j4 = j3;
                    y0Var2 = this.n;
                    if (y0Var2 != y0Var) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.i;
            Objects.requireNonNull(obj3);
            return f(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.i;
            if (obj4 != null) {
                return f(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase2).length() + 28);
        sb.append("Waited ");
        sb.append(j);
        sb.append(Stream.ID_UNKNOWN);
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase).length() + strConcat.length() + 21);
                sb2.append(strConcat);
                sb2.append(jConvert);
                sb2.append(Stream.ID_UNKNOWN);
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (z) {
                    string4 = string4.concat(",");
                }
                strConcat = string4.concat(Stream.ID_UNKNOWN);
            }
            if (z) {
                StringBuilder sb3 = new StringBuilder(strConcat.length() + 33);
                sb3.append(strConcat);
                sb3.append(nanos2);
                sb3.append(" nanoseconds ");
                strConcat = sb3.toString();
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        StringBuilder sb4 = new StringBuilder(string.length() + string3.length() + 5);
        sb4.append(string3);
        sb4.append(" for ");
        sb4.append(string);
        throw new TimeoutException(sb4.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String h() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb = new StringBuilder(41);
        sb.append("remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }

    public final void i(y0 y0Var) {
        y0Var.a = null;
        while (true) {
            y0 y0Var2 = this.n;
            if (y0Var2 == y0.c) {
                return;
            }
            y0 y0Var3 = null;
            while (y0Var2 != null) {
                y0 y0Var4 = y0Var2.b;
                if (y0Var2.a != null) {
                    y0Var3 = y0Var2;
                } else if (y0Var3 != null) {
                    y0Var3.b = y0Var4;
                    if (y0Var3.a == null) {
                    }
                } else if (!q.j(this, y0Var2, y0Var4)) {
                }
                y0Var2 = y0Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.i instanceof k0;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.i != null;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                string = h();
                int i = j75.a;
                if (string == null || string.isEmpty()) {
                    string = null;
                }
            } catch (RuntimeException | StackOverflowError e) {
                String strValueOf = String.valueOf(e.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 38);
                sb2.append("Exception thrown from implementation: ");
                sb2.append(strValueOf);
                string = sb2.toString();
            }
            if (string != null) {
                sb.append(", info=[");
                sb.append(string);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                b(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        y0 y0Var = y0.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.i;
            if (obj2 != null) {
                return f(obj2);
            }
            y0 y0Var2 = this.n;
            if (y0Var2 != y0Var) {
                y0 y0Var3 = new y0();
                do {
                    m35 m35Var = q;
                    m35Var.C(y0Var3, y0Var2);
                    if (m35Var.j(this, y0Var2, y0Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.i;
                            } else {
                                i(y0Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    y0Var2 = this.n;
                } while (y0Var2 != y0Var);
            }
            Object obj3 = this.i;
            Objects.requireNonNull(obj3);
            return f(obj3);
        }
        throw new InterruptedException();
    }
}
