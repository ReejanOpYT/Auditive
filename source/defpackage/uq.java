package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface uq {
    default void B(Object obj, gg2 gg2Var) {
        gg2Var.invoke(x(), obj);
    }

    void d(int i, Object obj);

    void e(Object obj);

    default void f() {
        Object objX = x();
        ks0 ks0Var = objX instanceof ks0 ? (ks0) objX : null;
        if (ks0Var != null) {
            ks0Var.i();
        }
    }

    void g(int i, int i2, int i3);

    void h(int i, int i2);

    void p();

    void v(int i, Object obj);

    default void w() {
    }

    Object x();
}
