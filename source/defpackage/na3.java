package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class na3 {
    public static final na3 i;
    public static final na3 m;
    public static final /* synthetic */ na3[] n;

    static {
        na3 na3Var = new na3("Min", 0);
        i = na3Var;
        na3 na3Var2 = new na3("Max", 1);
        m = na3Var2;
        n = new na3[]{na3Var, na3Var2};
    }

    public static na3 valueOf(String str) {
        return (na3) Enum.valueOf(na3.class, str);
    }

    public static na3[] values() {
        return (na3[]) n.clone();
    }
}
