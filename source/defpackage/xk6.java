package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xk6 {
    public static final xk6 i;
    public static final xk6 m;
    public static final xk6 n;
    public static final /* synthetic */ xk6[] o;

    static {
        xk6 xk6Var = new xk6("START", 0);
        i = xk6Var;
        xk6 xk6Var2 = new xk6("STOP", 1);
        m = xk6Var2;
        xk6 xk6Var3 = new xk6("STOP_AND_RESET_REPLAY_CACHE", 2);
        n = xk6Var3;
        o = new xk6[]{xk6Var, xk6Var2, xk6Var3};
    }

    public static xk6 valueOf(String str) {
        return (xk6) Enum.valueOf(xk6.class, str);
    }

    public static xk6[] values() {
        return (xk6[]) o.clone();
    }
}
