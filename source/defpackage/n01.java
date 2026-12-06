package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n01 {
    public static final n01 i;
    public static final n01 m;
    public static final n01 n;
    public static final /* synthetic */ n01[] o;

    static {
        n01 n01Var = new n01("CROSSED", 0);
        i = n01Var;
        n01 n01Var2 = new n01("NOT_CROSSED", 1);
        m = n01Var2;
        n01 n01Var3 = new n01("COLLAPSED", 2);
        n = n01Var3;
        o = new n01[]{n01Var, n01Var2, n01Var3};
    }

    public static n01 valueOf(String str) {
        return (n01) Enum.valueOf(n01.class, str);
    }

    public static n01[] values() {
        return (n01[]) o.clone();
    }
}
