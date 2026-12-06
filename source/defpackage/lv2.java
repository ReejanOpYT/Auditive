package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lv2 extends gv2 {
    public boolean o;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.m) {
            return;
        }
        if (!this.o) {
            c();
        }
        this.m = true;
    }

    @Override // defpackage.gv2, defpackage.sr6
    public final long i(t80 t80Var, long j) throws IOException {
        t80Var.getClass();
        if (j < 0) {
            ed0.d(g21.l(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.m) {
            ed0.l("closed");
            return 0L;
        }
        if (this.o) {
            return -1L;
        }
        long jI = super.i(t80Var, j);
        if (jI != -1) {
            return jI;
        }
        this.o = true;
        c();
        return -1L;
    }
}
