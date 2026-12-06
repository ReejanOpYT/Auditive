package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x82 {
    public static final x82 i;
    public static final /* synthetic */ x82[] m;

    /* JADX INFO: Fake field, exist only in values array */
    x82 EF0;

    static {
        x82 x82Var = new x82("Visible", 0);
        x82 x82Var2 = new x82("Clip", 1);
        i = x82Var2;
        m = new x82[]{x82Var, x82Var2, new x82("ExpandIndicator", 2), new x82("ExpandOrCollapseIndicator", 3)};
    }

    public static x82 valueOf(String str) {
        return (x82) Enum.valueOf(x82.class, str);
    }

    public static x82[] values() {
        return (x82[]) m.clone();
    }
}
