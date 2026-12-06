package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pd8 extends ud8 {
    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof ld8) {
            Throwable th = ((ld8) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof nd8) {
            throw new ExecutionException(((nd8) obj).a);
        }
        if (obj == ud8.o) {
            return null;
        }
        return obj;
    }

    public static Object f(pd8 pd8Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = pd8Var.get();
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

    public static void g(pd8 pd8Var) {
        for (td8 td8VarF = ud8.r.F(pd8Var); td8VarF != null; td8VarF = td8VarF.b) {
            Thread thread = td8VarF.a;
            if (thread != null) {
                td8VarF.a = null;
                LockSupport.unpark(thread);
            }
        }
        pd8Var.d();
        od8 od8VarG = ud8.r.G(pd8Var);
        od8 od8Var = null;
        while (od8VarG != null) {
            od8 od8Var2 = od8VarG.c;
            od8VarG.c = od8Var;
            od8Var = od8VarG;
            od8VarG = od8Var2;
        }
        while (od8Var != null) {
            Runnable runnable = od8Var.a;
            od8 od8Var3 = od8Var.c;
            Objects.requireNonNull(runnable);
            Executor executor = od8Var.b;
            Objects.requireNonNull(executor);
            i(runnable, executor);
            od8Var = od8Var3;
        }
    }

    public static void i(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger loggerB = ud8.p.b();
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            loggerB.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", g21.q(new StringBuilder(strValueOf.length() + 57 + strValueOf2.length()), "RuntimeException while executing runnable ", strValueOf, " with executor ", strValueOf2), (Throwable) e);
        }
    }

    @Override // defpackage.zp3
    public final void a(Runnable runnable, Executor executor) {
        od8 od8Var;
        od8 od8Var2 = od8.d;
        if (executor == null) {
            cr4.o("Executor was null.");
            return;
        }
        if (!isDone() && (od8Var = this.m) != od8Var2) {
            od8 od8Var3 = new od8(runnable, executor);
            do {
                od8Var3.c = od8Var;
                if (ud8.r.E(this, od8Var, od8Var3)) {
                    return;
                } else {
                    od8Var = this.m;
                }
            } while (od8Var != od8Var2);
        }
        i(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ld8 ld8Var;
        Object obj = this.i;
        if (obj != null) {
            return false;
        }
        if (ud8.q) {
            ld8Var = new ld8(new CancellationException("Future.cancel() was called."), z);
        } else {
            ld8Var = z ? ld8.c : ld8.d;
            Objects.requireNonNull(ld8Var);
        }
        if (!ud8.r.H(this, obj, ld8Var)) {
            return false;
        }
        g(this);
        return true;
    }

    public void d() {
    }

    public abstract String e();

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        td8 td8Var = td8.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.i;
        if (obj != null) {
            return c(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            td8 td8Var2 = this.n;
            if (td8Var2 != td8Var) {
                td8 td8Var3 = new td8();
                while (true) {
                    tl6 tl6Var = ud8.r;
                    tl6Var.C(td8Var3, td8Var2);
                    if (tl6Var.D(this, td8Var2, td8Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                b(td8Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.i;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        b(td8Var3);
                        break;
                    }
                    long j4 = j3;
                    td8Var2 = this.n;
                    if (td8Var2 != td8Var) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.i;
            Objects.requireNonNull(obj3);
            return c(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.i;
            if (obj4 != null) {
                return c(obj4);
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
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
        oj5.A(sb, "Waited ", j, Stream.ID_UNKNOWN);
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(jConvert).length() + strConcat.length() + 1 + String.valueOf(lowerCase).length());
                oj5.A(sb2, strConcat, jConvert, Stream.ID_UNKNOWN);
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (z) {
                    string4 = string4.concat(",");
                }
                strConcat = string4.concat(Stream.ID_UNKNOWN);
            }
            if (z) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(nanos2).length() + strConcat.length() + 13);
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
        throw new TimeoutException(oj5.p(new StringBuilder(string3.length() + 5 + string.length()), string3, " for ", string));
    }

    public final void h(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            if (objF == null) {
                sb.append("null");
            } else if (objF == this) {
                sb.append("this future");
            } else {
                sb.append(objF.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objF)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.i instanceof ld8;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.i != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.i instanceof ld8) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            h(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                strConcat = e();
                if (strConcat == null || strConcat.isEmpty()) {
                    strConcat = null;
                }
            } catch (Throwable th) {
                if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                    throw th;
                }
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th.getClass()));
            }
            if (strConcat != null) {
                sb.append(", info=[");
                sb.append(strConcat);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                h(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        td8 td8Var = td8.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.i;
            if (obj2 != null) {
                return c(obj2);
            }
            td8 td8Var2 = this.n;
            if (td8Var2 != td8Var) {
                td8 td8Var3 = new td8();
                do {
                    tl6 tl6Var = ud8.r;
                    tl6Var.C(td8Var3, td8Var2);
                    if (tl6Var.D(this, td8Var2, td8Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.i;
                            } else {
                                b(td8Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return c(obj);
                    }
                    td8Var2 = this.n;
                } while (td8Var2 != td8Var);
            }
            Object obj3 = this.i;
            Objects.requireNonNull(obj3);
            return c(obj3);
        }
        throw new InterruptedException();
    }
}
