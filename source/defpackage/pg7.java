package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pg7 {
    public static final pg7 i;
    public static final pg7 m;
    public static final pg7 n;
    public static final pg7 o;
    public static final /* synthetic */ pg7[] p;

    static {
        pg7 pg7Var = new pg7("SUCCESSFUL", 0);
        i = pg7Var;
        pg7 pg7Var2 = new pg7("REREGISTER", 1);
        m = pg7Var2;
        pg7 pg7Var3 = new pg7("CANCELLED", 2);
        n = pg7Var3;
        pg7 pg7Var4 = new pg7("ALREADY_SELECTED", 3);
        o = pg7Var4;
        p = new pg7[]{pg7Var, pg7Var2, pg7Var3, pg7Var4};
    }

    public static pg7 valueOf(String str) {
        return (pg7) Enum.valueOf(pg7.class, str);
    }

    public static pg7[] values() {
        return (pg7[]) p.clone();
    }
}
