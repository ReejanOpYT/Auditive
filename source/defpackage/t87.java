package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t87 {
    public static final ThreadLocal a = new ThreadLocal();

    public static cw1 a() {
        ThreadLocal threadLocal = a;
        cw1 cw1Var = (cw1) threadLocal.get();
        if (cw1Var != null) {
            return cw1Var;
        }
        t50 t50Var = new t50(Thread.currentThread());
        threadLocal.set(t50Var);
        return t50Var;
    }
}
