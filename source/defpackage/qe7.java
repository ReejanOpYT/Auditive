package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qe7 implements Executor {
    public final Executor i;
    public final ArrayDeque m;
    public Runnable n;
    public final Object o;

    public qe7(Executor executor) {
        executor.getClass();
        this.i = executor;
        this.m = new ArrayDeque();
        this.o = new Object();
    }

    public final void a() {
        synchronized (this.o) {
            Object objPoll = this.m.poll();
            Runnable runnable = (Runnable) objPoll;
            this.n = runnable;
            if (objPoll != null) {
                this.i.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.o) {
            this.m.offer(new re(runnable, this, (byte) 16));
            if (this.n == null) {
                a();
            }
        }
    }
}
