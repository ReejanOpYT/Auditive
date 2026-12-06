package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kg5 {
    public static final kg5 i;
    public static final kg5 m;
    public static final kg5 n;
    public static final kg5 o;
    public static final /* synthetic */ kg5[] p;

    static {
        kg5 kg5Var = new kg5("DATE_DESC", 0);
        i = kg5Var;
        kg5 kg5Var2 = new kg5("DATE_ASC", 1);
        m = kg5Var2;
        kg5 kg5Var3 = new kg5("NAME", 2);
        n = kg5Var3;
        kg5 kg5Var4 = new kg5("TRACK_COUNT", 3);
        o = kg5Var4;
        p = new kg5[]{kg5Var, kg5Var2, kg5Var3, kg5Var4};
    }

    public static kg5 valueOf(String str) {
        return (kg5) Enum.valueOf(kg5.class, str);
    }

    public static kg5[] values() {
        return (kg5[]) p.clone();
    }
}
