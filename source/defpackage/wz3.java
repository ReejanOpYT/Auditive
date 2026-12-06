package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wz3 implements db4 {
    public db4[] a;

    @Override // defpackage.db4
    public final dp5 a(Class cls) {
        for (db4 db4Var : this.a) {
            if (db4Var.b(cls)) {
                return db4Var.a(cls);
            }
        }
        ed0.h("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.db4
    public final boolean b(Class cls) {
        for (db4 db4Var : this.a) {
            if (db4Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
