package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hv1 {
    public static final hv1 i;
    public static final hv1 m;
    public static final hv1 n;
    public static final hv1 o;
    public static final hv1 p;
    public static final /* synthetic */ hv1[] q;

    static {
        hv1 hv1Var = new hv1("ACTION", 0);
        i = hv1Var;
        hv1 hv1Var2 = new hv1("TOGGLE", 1);
        m = hv1Var2;
        hv1 hv1Var3 = new hv1("SLIDER", 2);
        n = hv1Var3;
        hv1 hv1Var4 = new hv1("THEME_SELECTOR", 3);
        o = hv1Var4;
        hv1 hv1Var5 = new hv1("ACCENT_PICKER", 4);
        p = hv1Var5;
        q = new hv1[]{hv1Var, hv1Var2, hv1Var3, hv1Var4, hv1Var5, new hv1("CUSTOM", 5)};
    }

    public static hv1 valueOf(String str) {
        return (hv1) Enum.valueOf(hv1.class, str);
    }

    public static hv1[] values() {
        return (hv1[]) q.clone();
    }
}
