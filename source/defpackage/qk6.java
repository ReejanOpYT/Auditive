package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qk6 {
    public static final qk6 i;
    public static final qk6 m;
    public static final /* synthetic */ qk6[] n;

    static {
        qk6 qk6Var = new qk6("Select", 0);
        i = qk6Var;
        qk6 qk6Var2 = new qk6("Preview", 1);
        m = qk6Var2;
        n = new qk6[]{qk6Var, qk6Var2};
    }

    public static qk6 valueOf(String str) {
        return (qk6) Enum.valueOf(qk6.class, str);
    }

    public static qk6[] values() {
        return (qk6[]) n.clone();
    }
}
