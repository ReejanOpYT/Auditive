package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pz5 implements oz5 {
    public static final pz5 a = new pz5();

    @Override // defpackage.oz5
    public final me4 a(me4 me4Var, float f, boolean z) {
        if (f <= 0.0d) {
            a43.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return me4Var.then(new cj3(f, z));
    }
}
