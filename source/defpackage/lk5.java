package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lk5 {
    public static final lk5 i;
    public static final lk5 m;
    public static final lk5 n;
    public static final /* synthetic */ lk5[] o;

    static {
        lk5 lk5Var = new lk5("DEFAULT", 0);
        i = lk5Var;
        lk5 lk5Var2 = new lk5("VERY_LOW", 1);
        m = lk5Var2;
        lk5 lk5Var3 = new lk5("HIGHEST", 2);
        n = lk5Var3;
        o = new lk5[]{lk5Var, lk5Var2, lk5Var3};
    }

    public static lk5 valueOf(String str) {
        return (lk5) Enum.valueOf(lk5.class, str);
    }

    public static lk5[] values() {
        return (lk5[]) o.clone();
    }
}
