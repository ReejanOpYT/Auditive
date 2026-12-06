package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    public static final p0 d = new p0();
    public final Runnable a;
    public final Executor b;
    public p0 c;

    public p0() {
        this.a = null;
        this.b = null;
    }

    public p0(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
