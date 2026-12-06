package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ri4 {
    public static final ri4 i;
    public static final ri4 m;
    public static final /* synthetic */ ri4[] n;

    static {
        ri4 ri4Var = new ri4("Interactive", 0);
        i = ri4Var;
        ri4 ri4Var2 = new ri4("Unbounded", 1);
        ri4 ri4Var3 = new ri4("Disabled", 2);
        m = ri4Var3;
        n = new ri4[]{ri4Var, ri4Var2, ri4Var3};
    }

    public static ri4 valueOf(String str) {
        return (ri4) Enum.valueOf(ri4.class, str);
    }

    public static ri4[] values() {
        return (ri4[]) n.clone();
    }
}
