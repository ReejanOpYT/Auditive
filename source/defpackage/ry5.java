package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ry5 {
    public static final ry5 i;
    public static final ry5 m;
    public static final /* synthetic */ ry5[] n;

    /* JADX INFO: Fake field, exist only in values array */
    ry5 EF0;

    static {
        ry5 ry5Var = new ry5("AUTOMATIC", 0);
        ry5 ry5Var2 = new ry5("TRUNCATE", 1);
        i = ry5Var2;
        ry5 ry5Var3 = new ry5("WRITE_AHEAD_LOGGING", 2);
        m = ry5Var3;
        n = new ry5[]{ry5Var, ry5Var2, ry5Var3};
    }

    public static ry5 valueOf(String str) {
        return (ry5) Enum.valueOf(ry5.class, str);
    }

    public static ry5[] values() {
        return (ry5[]) n.clone();
    }
}
