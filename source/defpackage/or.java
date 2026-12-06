package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class or {
    public static final int a;

    static {
        Object dx5Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            dx5Var = property != null ? dw6.M(10, property) : null;
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Integer num = (Integer) (dx5Var instanceof dx5 ? null : dx5Var);
        a = num != null ? num.intValue() : 2097152;
    }
}
