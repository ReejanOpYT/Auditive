package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xk0 {
    public static final xk0 i;
    public static final xk0 m;
    public static final /* synthetic */ xk0[] n;

    static {
        xk0 xk0Var = new xk0("GCM", 0);
        i = xk0Var;
        xk0 xk0Var2 = new xk0("CBC", 1);
        m = xk0Var2;
        n = new xk0[]{xk0Var, xk0Var2};
    }

    public static xk0 valueOf(String str) {
        return (xk0) Enum.valueOf(xk0.class, str);
    }

    public static xk0[] values() {
        return (xk0[]) n.clone();
    }
}
