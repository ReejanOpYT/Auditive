package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tz4 {
    public static final tz4 i;
    public static final tz4 m;
    public static final /* synthetic */ tz4[] n;

    static {
        tz4 tz4Var = new tz4("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        i = tz4Var;
        tz4 tz4Var2 = new tz4("DROP_WORK_REQUEST", 1);
        m = tz4Var2;
        n = new tz4[]{tz4Var, tz4Var2};
    }

    public static tz4 valueOf(String str) {
        return (tz4) Enum.valueOf(tz4.class, str);
    }

    public static tz4[] values() {
        return (tz4[]) n.clone();
    }
}
