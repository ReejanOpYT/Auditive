package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc2 implements sr6 {
    public final sr6 i;

    public uc2(sr6 sr6Var) {
        sr6Var.getClass();
        this.i = sr6Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i.close();
    }

    @Override // defpackage.sr6
    public long i(t80 t80Var, long j) {
        t80Var.getClass();
        return this.i.i(t80Var, j);
    }

    @Override // defpackage.sr6
    public final x97 timeout() {
        return this.i.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.i + ')';
    }
}
