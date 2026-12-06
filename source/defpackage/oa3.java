package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oa3 {
    public static final oa3 i;
    public static final oa3 m;
    public static final /* synthetic */ oa3[] n;

    static {
        oa3 oa3Var = new oa3("Min", 0);
        i = oa3Var;
        oa3 oa3Var2 = new oa3("Max", 1);
        m = oa3Var2;
        n = new oa3[]{oa3Var, oa3Var2};
    }

    public static oa3 valueOf(String str) {
        return (oa3) Enum.valueOf(oa3.class, str);
    }

    public static oa3[] values() {
        return (oa3[]) n.clone();
    }
}
