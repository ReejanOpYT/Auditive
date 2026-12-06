package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vz3 implements cb4 {
    public cb4[] a;

    @Override // defpackage.cb4
    public final cp5 a(Class cls) {
        for (cb4 cb4Var : this.a) {
            if (cb4Var.b(cls)) {
                return cb4Var.a(cls);
            }
        }
        ed0.h("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.cb4
    public final boolean b(Class cls) {
        for (cb4 cb4Var : this.a) {
            if (cb4Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
