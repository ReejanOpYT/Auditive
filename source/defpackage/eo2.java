package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eo2 {
    public static final eo2 i;
    public static final eo2 m;
    public static final eo2 n;
    public static final eo2 o;
    public static final /* synthetic */ eo2[] p;

    static {
        eo2 eo2Var = new eo2("SINGLE", 0);
        i = eo2Var;
        eo2 eo2Var2 = new eo2("TOP", 1);
        m = eo2Var2;
        eo2 eo2Var3 = new eo2("MIDDLE", 2);
        n = eo2Var3;
        eo2 eo2Var4 = new eo2("BOTTOM", 3);
        o = eo2Var4;
        p = new eo2[]{eo2Var, eo2Var2, eo2Var3, eo2Var4};
    }

    public static eo2 valueOf(String str) {
        return (eo2) Enum.valueOf(eo2.class, str);
    }

    public static eo2[] values() {
        return (eo2[]) p.clone();
    }
}
