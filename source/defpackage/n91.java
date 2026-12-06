package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n91 extends cx1 {
    public static final n91 o;
    public tz0 n;

    static {
        int i = t27.c;
        int i2 = t27.d;
        long j = t27.e;
        String str = t27.a;
        n91 n91Var = new n91();
        n91Var.n = new tz0(i, i2, j, str);
        o = n91Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.nz0
    public final void e0(lz0 lz0Var, Runnable runnable) {
        tz0.h(this.n, runnable, 6);
    }

    @Override // defpackage.nz0
    public final void f0(lz0 lz0Var, Runnable runnable) {
        tz0.h(this.n, runnable, 2);
    }

    @Override // defpackage.nz0
    public final nz0 h0(int i) {
        zc1.g(1);
        return 1 >= t27.c ? this : super.h0(1);
    }

    @Override // defpackage.nz0
    public final String toString() {
        return "Dispatchers.Default";
    }
}
