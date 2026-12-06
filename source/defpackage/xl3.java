package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xl3 {
    public static final xl3 i;
    public static final xl3 m;
    public static final xl3 n;
    public static final /* synthetic */ xl3[] o;

    static {
        xl3 xl3Var = new xl3("SYNCHRONIZED", 0);
        i = xl3Var;
        xl3 xl3Var2 = new xl3("PUBLICATION", 1);
        m = xl3Var2;
        xl3 xl3Var3 = new xl3("NONE", 2);
        n = xl3Var3;
        o = new xl3[]{xl3Var, xl3Var2, xl3Var3};
    }

    public static xl3 valueOf(String str) {
        return (xl3) Enum.valueOf(xl3.class, str);
    }

    public static xl3[] values() {
        return (xl3[]) o.clone();
    }
}
