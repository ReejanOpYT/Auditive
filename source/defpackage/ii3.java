package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ii3 {
    public static final ii3 i;
    public static final ii3 m;
    public static final ii3 n;
    public static final /* synthetic */ ii3[] o;

    static {
        ii3 ii3Var = new ii3("InMeasureBlock", 0);
        i = ii3Var;
        ii3 ii3Var2 = new ii3("InLayoutBlock", 1);
        m = ii3Var2;
        ii3 ii3Var3 = new ii3("NotUsed", 2);
        n = ii3Var3;
        o = new ii3[]{ii3Var, ii3Var2, ii3Var3};
    }

    public static ii3 valueOf(String str) {
        return (ii3) Enum.valueOf(ii3.class, str);
    }

    public static ii3[] values() {
        return (ii3[]) o.clone();
    }
}
