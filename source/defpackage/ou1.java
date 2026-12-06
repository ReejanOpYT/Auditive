package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ou1 {
    public static final ou1 i;
    public static final ou1 m;
    public static final ou1 n;
    public static final /* synthetic */ ou1[] o;

    static {
        ou1 ou1Var = new ou1("PreEnter", 0);
        i = ou1Var;
        ou1 ou1Var2 = new ou1("Visible", 1);
        m = ou1Var2;
        ou1 ou1Var3 = new ou1("PostExit", 2);
        n = ou1Var3;
        o = new ou1[]{ou1Var, ou1Var2, ou1Var3};
    }

    public static ou1 valueOf(String str) {
        return (ou1) Enum.valueOf(ou1.class, str);
    }

    public static ou1[] values() {
        return (ou1[]) o.clone();
    }
}
