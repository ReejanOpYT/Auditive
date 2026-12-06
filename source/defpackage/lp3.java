package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lp3 {
    public static g93 a(long j, Object obj) {
        g93 g93Var = (g93) vj7.j(j, obj);
        if (((i2) g93Var).i) {
            return g93Var;
        }
        int size = g93Var.size();
        g93 g93VarC = g93Var.c(size == 0 ? 10 : size * 2);
        vj7.r(j, obj, g93VarC);
        return g93VarC;
    }
}
