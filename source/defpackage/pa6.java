package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pa6 implements Executor {
    public final Executor m;
    public volatile Runnable o;
    public final ArrayDeque i = new ArrayDeque();
    public final Object n = new Object();

    public pa6(Executor executor) {
        this.m = executor;
    }

    public final void a() {
        synchronized (this.n) {
            try {
                Runnable runnable = (Runnable) this.i.poll();
                this.o = runnable;
                if (runnable != null) {
                    this.m.execute(this.o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.n) {
            try {
                this.i.add(new v4((Object) this, (Object) runnable, false, (byte) 11));
                if (this.o == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
