package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jg1 implements Closeable {
    public final hg1 i;
    public boolean m;
    public final /* synthetic */ ng1 n;

    public jg1(ng1 ng1Var, hg1 hg1Var) {
        this.n = ng1Var;
        this.i = hg1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.m) {
            return;
        }
        this.m = true;
        ng1 ng1Var = this.n;
        synchronized (ng1Var) {
            hg1 hg1Var = this.i;
            int i = hg1Var.h - 1;
            hg1Var.h = i;
            if (i == 0 && hg1Var.f) {
                gt5 gt5Var = ng1.B;
                ng1Var.B(hg1Var);
            }
        }
    }
}
