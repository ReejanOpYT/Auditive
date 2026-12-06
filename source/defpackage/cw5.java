package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cw5 {
    public static final cw5 i;
    public static final cw5 m;
    public static final /* synthetic */ cw5[] n;

    static {
        cw5 cw5Var = new cw5("Ltr", 0);
        i = cw5Var;
        cw5 cw5Var2 = new cw5("Rtl", 1);
        m = cw5Var2;
        n = new cw5[]{cw5Var, cw5Var2};
    }

    public static cw5 valueOf(String str) {
        return (cw5) Enum.valueOf(cw5.class, str);
    }

    public static cw5[] values() {
        return (cw5[]) n.clone();
    }
}
