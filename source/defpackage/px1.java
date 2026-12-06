package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class px1 {
    public static final px1 i;
    public static final /* synthetic */ px1[] m;

    /* JADX INFO: Fake field, exist only in values array */
    px1 EF0;

    static {
        px1 px1Var = new px1("IGNORE", 0);
        px1 px1Var2 = new px1("RESPECT_PERFORMANCE", 1);
        i = px1Var2;
        m = new px1[]{px1Var, px1Var2, new px1("RESPECT_ALL", 2)};
    }

    public static px1 valueOf(String str) {
        return (px1) Enum.valueOf(px1.class, str);
    }

    public static px1[] values() {
        return (px1[]) m.clone();
    }
}
