package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nt4 {
    public static final nt4 i;
    public static final nt4 m;
    public static final /* synthetic */ nt4[] n;

    static {
        nt4 nt4Var = new nt4("Min", 0);
        i = nt4Var;
        nt4 nt4Var2 = new nt4("Max", 1);
        m = nt4Var2;
        n = new nt4[]{nt4Var, nt4Var2};
    }

    public static nt4 valueOf(String str) {
        return (nt4) Enum.valueOf(nt4.class, str);
    }

    public static nt4[] values() {
        return (nt4[]) n.clone();
    }
}
