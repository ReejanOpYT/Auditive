package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o38 extends Exception {
    public final dv0 i;

    public o38(dv0 dv0Var) {
        if ((dv0Var.m == 0 || dv0Var.n == null) ? false : true) {
            this.i = dv0Var;
        } else {
            ed0.j("ResolvableConnectionException can only be created with a connection result containing a resolution.");
            throw null;
        }
    }
}
