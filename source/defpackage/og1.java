package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class og1 extends Exception {
    public final Throwable i;

    public og1(Throwable th, nz0 nz0Var, lz0 lz0Var) {
        super("Coroutine dispatcher " + nz0Var + " threw an exception, context = " + lz0Var, th);
        this.i = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.i;
    }
}
