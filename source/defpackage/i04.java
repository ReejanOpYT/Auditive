package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class i04 {
    public static g04 a(Object obj, Object obj2) {
        g04 g04VarB = (g04) obj;
        g04 g04Var = (g04) obj2;
        if (!g04Var.isEmpty()) {
            if (!g04VarB.i) {
                g04VarB = g04VarB.b();
            }
            g04VarB.a();
            if (!g04Var.isEmpty()) {
                g04VarB.putAll(g04Var);
            }
        }
        return g04VarB;
    }
}
