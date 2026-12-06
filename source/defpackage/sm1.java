package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sm1 {
    public static final sm1 i;
    public static final sm1 m;
    public static final sm1 n;
    public static final /* synthetic */ sm1[] o;

    static {
        sm1 sm1Var = new sm1("Yes", 0);
        i = sm1Var;
        sm1 sm1Var2 = new sm1("No", 1);
        m = sm1Var2;
        sm1 sm1Var3 = new sm1("NotInitialized", 2);
        n = sm1Var3;
        o = new sm1[]{sm1Var, sm1Var2, sm1Var3};
    }

    public static sm1 valueOf(String str) {
        return (sm1) Enum.valueOf(sm1.class, str);
    }

    public static sm1[] values() {
        return (sm1[]) o.clone();
    }
}
