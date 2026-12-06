package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qf0 {
    public static final qf0 i;
    public static final qf0 m;
    public static final qf0 n;
    public static final /* synthetic */ qf0[] o;

    static {
        qf0 qf0Var = new qf0("APPLE", 0);
        i = qf0Var;
        qf0 qf0Var2 = new qf0("TIDAL", 1);
        m = qf0Var2;
        qf0 qf0Var3 = new qf0("COMMUNITY", 2);
        n = qf0Var3;
        o = new qf0[]{qf0Var, qf0Var2, qf0Var3};
    }

    public static qf0 valueOf(String str) {
        return (qf0) Enum.valueOf(qf0.class, str);
    }

    public static qf0[] values() {
        return (qf0[]) o.clone();
    }
}
