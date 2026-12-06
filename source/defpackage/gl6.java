package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gl6 {
    public static final gl6 i;
    public static final gl6 m;
    public static final gl6 n;
    public static final /* synthetic */ gl6[] o;

    static {
        gl6 gl6Var = new gl6("Hidden", 0);
        i = gl6Var;
        gl6 gl6Var2 = new gl6("Expanded", 1);
        m = gl6Var2;
        gl6 gl6Var3 = new gl6("PartiallyExpanded", 2);
        n = gl6Var3;
        o = new gl6[]{gl6Var, gl6Var2, gl6Var3};
    }

    public static gl6 valueOf(String str) {
        return (gl6) Enum.valueOf(gl6.class, str);
    }

    public static gl6[] values() {
        return (gl6[]) o.clone();
    }
}
