package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aw3 {
    public static final aw3 i;
    public static final aw3 m;
    public static final aw3 n;
    public static final /* synthetic */ aw3[] o;

    static {
        aw3 aw3Var = new aw3("Original", 0);
        i = aw3Var;
        aw3 aw3Var2 = new aw3("Romanized", 1);
        m = aw3Var2;
        aw3 aw3Var3 = new aw3("Translated", 2);
        n = aw3Var3;
        o = new aw3[]{aw3Var, aw3Var2, aw3Var3};
    }

    public static aw3 valueOf(String str) {
        return (aw3) Enum.valueOf(aw3.class, str);
    }

    public static aw3[] values() {
        return (aw3[]) o.clone();
    }
}
