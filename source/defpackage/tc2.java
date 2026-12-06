package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tc2 implements bn6 {
    public final bn6 i;

    public tc2(bn6 bn6Var) {
        bn6Var.getClass();
        this.i = bn6Var;
    }

    @Override // defpackage.bn6
    public void K(t80 t80Var, long j) {
        t80Var.getClass();
        this.i.K(t80Var, j);
    }

    @Override // defpackage.bn6, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.i.close();
    }

    @Override // defpackage.bn6, java.io.Flushable
    public void flush() {
        this.i.flush();
    }

    @Override // defpackage.bn6
    public final x97 timeout() {
        return this.i.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.i + ')';
    }
}
