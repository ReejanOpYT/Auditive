package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class be8 extends pd8 implements RunnableFuture {
    public volatile ae8 s;

    public be8(Callable callable) {
        this.s = new ae8(this, callable);
    }

    @Override // defpackage.pd8
    public final void d() {
        ae8 ae8Var;
        Object obj = this.i;
        if ((obj instanceof ld8) && ((ld8) obj).a && (ae8Var = this.s) != null) {
            rs1 rs1Var = ae8.o;
            rs1 rs1Var2 = ae8.n;
            Runnable runnable = (Runnable) ae8Var.get();
            if (runnable instanceof Thread) {
                vd8 vd8Var = new vd8(ae8Var);
                vd8Var.a(Thread.currentThread());
                if (ae8Var.compareAndSet(runnable, vd8Var)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) ae8Var.getAndSet(rs1Var2)) == rs1Var) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) ae8Var.getAndSet(rs1Var2)) == rs1Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.s = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pd8
    public final String e() {
        ae8 ae8Var = this.s;
        if (ae8Var != null) {
            String string = ae8Var.toString();
            return oj5.p(new StringBuilder(string.length() + 7), "task=[", string, "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb = new StringBuilder(String.valueOf(delay).length() + 21);
        sb.append("remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        ae8 ae8Var = this.s;
        if (ae8Var != null) {
            ae8Var.run();
        }
        this.s = null;
    }
}
