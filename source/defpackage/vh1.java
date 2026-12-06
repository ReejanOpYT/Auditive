package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vh1 extends IllegalStateException {
    public final String i;

    public vh1(pw2 pw2Var) {
        pw2Var.getClass();
        this.i = "Response already received: " + pw2Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.i;
    }
}
