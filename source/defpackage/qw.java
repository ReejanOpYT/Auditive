package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface qw {
    default Object a(pw pwVar) {
        pwVar.getClass();
        Object obj = ((ku0) this).c().get(pwVar);
        if (obj != null) {
            return obj;
        }
        ed0.g(pwVar, "No instance for key ");
        return null;
    }

    Object b(pw pwVar, qf2 qf2Var);
}
