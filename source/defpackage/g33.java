package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g33 {
    public static final g33 i;
    public static final g33 m;
    public static final g33 n;
    public static final /* synthetic */ g33[] o;

    static {
        g33 g33Var = new g33("Yes", 0);
        i = g33Var;
        g33 g33Var2 = new g33("No", 1);
        m = g33Var2;
        g33 g33Var3 = new g33("NotInitialized", 2);
        n = g33Var3;
        o = new g33[]{g33Var, g33Var2, g33Var3};
    }

    public static g33 valueOf(String str) {
        return (g33) Enum.valueOf(g33.class, str);
    }

    public static g33[] values() {
        return (g33[]) o.clone();
    }
}
