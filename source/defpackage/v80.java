package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v80 {
    public static final v80 i;
    public static final v80 m;
    public static final v80 n;
    public static final /* synthetic */ v80[] o;

    static {
        v80 v80Var = new v80("SUSPEND", 0);
        i = v80Var;
        v80 v80Var2 = new v80("DROP_OLDEST", 1);
        m = v80Var2;
        v80 v80Var3 = new v80("DROP_LATEST", 2);
        n = v80Var3;
        o = new v80[]{v80Var, v80Var2, v80Var3};
    }

    public static v80 valueOf(String str) {
        return (v80) Enum.valueOf(v80.class, str);
    }

    public static v80[] values() {
        return (v80[]) o.clone();
    }
}
