package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wo2 {
    public static final wo2 i;
    public static final wo2 m;
    public static final wo2 n;
    public static final /* synthetic */ wo2[] o;

    static {
        wo2 wo2Var = new wo2("None", 0);
        i = wo2Var;
        wo2 wo2Var2 = new wo2("Selection", 1);
        m = wo2Var2;
        wo2 wo2Var3 = new wo2("Cursor", 2);
        n = wo2Var3;
        o = new wo2[]{wo2Var, wo2Var2, wo2Var3};
    }

    public static wo2 valueOf(String str) {
        return (wo2) Enum.valueOf(wo2.class, str);
    }

    public static wo2[] values() {
        return (wo2[]) o.clone();
    }
}
