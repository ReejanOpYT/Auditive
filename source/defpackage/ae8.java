package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ae8 extends AtomicReference implements Runnable {
    public static final rs1 n;
    public static final rs1 o;
    public final Callable i;
    public final /* synthetic */ be8 m;

    static {
        byte b = 2;
        n = new rs1(b);
        o = new rs1(b);
    }

    public ae8(be8 be8Var, Callable callable) {
        this.m = be8Var;
        callable.getClass();
        this.i = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        vd8 vd8Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof vd8;
            rs1 rs1Var = o;
            if (!z2) {
                if (runnable != rs1Var) {
                    break;
                }
            } else {
                vd8Var = (vd8) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rs1Var || compareAndSet(runnable, rs1Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(vd8Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        Thread threadCurrentThread = Thread.currentThread();
        if (compareAndSet(null, threadCurrentThread)) {
            be8 be8Var = this.m;
            boolean zIsDone = be8Var.isDone();
            rs1 rs1Var = n;
            if (zIsDone) {
                objCall = null;
            } else {
                try {
                    objCall = this.i.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, rs1Var)) {
                            a(threadCurrentThread);
                        }
                        boolean zH = ud8.r.H(be8Var, null, new nd8(th));
                        if (zH) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (!compareAndSet(threadCurrentThread, rs1Var)) {
                            a(threadCurrentThread);
                        }
                        if (ud8.r.H(be8Var, null, ud8.o)) {
                            pd8.g(be8Var);
                        }
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, rs1Var)) {
                a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            if (objCall == null) {
                objCall = ud8.o;
            }
            if (ud8.r.H(be8Var, null, objCall)) {
                pd8.g(be8Var);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strP;
        Runnable runnable = (Runnable) get();
        if (runnable == n) {
            strP = "running=[DONE]";
        } else if (runnable instanceof vd8) {
            strP = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            strP = oj5.p(new StringBuilder(String.valueOf(name).length() + 21), "running=[RUNNING ON ", name, "]");
        } else {
            strP = "running=[NOT STARTED YET]";
        }
        String string = this.i.toString();
        return oj5.p(new StringBuilder(strP.length() + 2 + String.valueOf(string).length()), strP, ", ", string);
    }
}
