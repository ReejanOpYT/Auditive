package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class od8 {
    public static final od8 d = new od8();
    public final Runnable a;
    public final Executor b;
    public od8 c;

    public od8() {
        this.a = null;
        this.b = null;
    }

    public od8(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
