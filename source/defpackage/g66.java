package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g66 {
    public static final g66 i;
    public static final g66 m;
    public static final g66 n;
    public static final g66 o;
    public static final /* synthetic */ g66[] p;

    static {
        g66 g66Var = new g66("IDLE", 0);
        i = g66Var;
        g66 g66Var2 = new g66("LOADING", 1);
        m = g66Var2;
        g66 g66Var3 = new g66("EMPTY", 2);
        n = g66Var3;
        g66 g66Var4 = new g66("RESULTS", 3);
        o = g66Var4;
        p = new g66[]{g66Var, g66Var2, g66Var3, g66Var4};
    }

    public static g66 valueOf(String str) {
        return (g66) Enum.valueOf(g66.class, str);
    }

    public static g66[] values() {
        return (g66[]) p.clone();
    }
}
