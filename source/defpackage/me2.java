package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class me2 extends RuntimeException {
    public final ne2 i;
    public final Throwable m;

    public me2(ne2 ne2Var, Throwable th) {
        super(th);
        this.i = ne2Var;
        this.m = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.m;
    }
}
