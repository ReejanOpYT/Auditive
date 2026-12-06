package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ra3 {
    public static final ra3 i;
    public static final ra3 m;
    public static final /* synthetic */ ra3[] n;

    static {
        ra3 ra3Var = new ra3("Width", 0);
        i = ra3Var;
        ra3 ra3Var2 = new ra3("Height", 1);
        m = ra3Var2;
        n = new ra3[]{ra3Var, ra3Var2};
    }

    public static ra3 valueOf(String str) {
        return (ra3) Enum.valueOf(ra3.class, str);
    }

    public static ra3[] values() {
        return (ra3[]) n.clone();
    }
}
