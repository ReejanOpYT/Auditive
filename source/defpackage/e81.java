package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e81 extends cx1 implements Executor {
    public static final e81 n = new e81();
    public static final nz0 o;

    static {
        lj7 lj7Var = lj7.n;
        int i = c07.a;
        if (64 >= i) {
            i = 64;
        }
        o = lj7Var.h0(dj6.r(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        e0(mt1.i, runnable);
    }

    @Override // defpackage.nz0
    public final void f0(lz0 lz0Var, Runnable runnable) {
        o.f0(lz0Var, runnable);
    }

    @Override // defpackage.nz0
    public final nz0 h0(int i) {
        return lj7.n.h0(1);
    }

    @Override // defpackage.nz0
    public final String toString() {
        return "Dispatchers.IO";
    }
}
