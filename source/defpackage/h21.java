package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h21 {
    public static final h21 i;
    public static final h21 m;
    public static final h21 n;
    public static final /* synthetic */ h21[] o;

    static {
        h21 h21Var = new h21("None", 0);
        i = h21Var;
        h21 h21Var2 = new h21("Cancelled", 1);
        m = h21Var2;
        h21 h21Var3 = new h21("Redirected", 2);
        n = h21Var3;
        o = new h21[]{h21Var, h21Var2, h21Var3, new h21("RedirectCancelled", 3)};
    }

    public static h21 valueOf(String str) {
        return (h21) Enum.valueOf(h21.class, str);
    }

    public static h21[] values() {
        return (h21[]) o.clone();
    }
}
