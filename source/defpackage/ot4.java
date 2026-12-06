package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ot4 {
    public static final ot4 i;
    public static final ot4 m;
    public static final /* synthetic */ ot4[] n;

    static {
        ot4 ot4Var = new ot4("Width", 0);
        i = ot4Var;
        ot4 ot4Var2 = new ot4("Height", 1);
        m = ot4Var2;
        n = new ot4[]{ot4Var, ot4Var2};
    }

    public static ot4 valueOf(String str) {
        return (ot4) Enum.valueOf(ot4.class, str);
    }

    public static ot4[] values() {
        return (ot4[]) n.clone();
    }
}
