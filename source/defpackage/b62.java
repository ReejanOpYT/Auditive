package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b62 {
    public static final b62 i;
    public static final b62 m;
    public static final /* synthetic */ b62[] n;

    static {
        b62 b62Var = new b62("TOP_DOWN", 0);
        i = b62Var;
        b62 b62Var2 = new b62("BOTTOM_UP", 1);
        m = b62Var2;
        n = new b62[]{b62Var, b62Var2};
    }

    public static b62 valueOf(String str) {
        return (b62) Enum.valueOf(b62.class, str);
    }

    public static b62[] values() {
        return (b62[]) n.clone();
    }
}
