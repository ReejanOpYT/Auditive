package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xo6 {
    public static final xo6 i;
    public static final xo6 m;
    public static final /* synthetic */ xo6[] n;

    static {
        xo6 xo6Var = new xo6("Short", 0);
        i = xo6Var;
        xo6 xo6Var2 = new xo6("Long", 1);
        xo6 xo6Var3 = new xo6("Indefinite", 2);
        m = xo6Var3;
        n = new xo6[]{xo6Var, xo6Var2, xo6Var3};
    }

    public static xo6 valueOf(String str) {
        return (xo6) Enum.valueOf(xo6.class, str);
    }

    public static xo6[] values() {
        return (xo6[]) n.clone();
    }
}
