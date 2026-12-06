package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class el0 {
    public static final el0 i;
    public static final el0 m;
    public static final el0 n;
    public static final /* synthetic */ el0[] o;

    static {
        el0 el0Var = new el0("NONE", 0);
        i = el0Var;
        el0 el0Var2 = new el0("ALL_JSON_OBJECTS", 1);
        m = el0Var2;
        el0 el0Var3 = new el0("POLYMORPHIC", 2);
        n = el0Var3;
        o = new el0[]{el0Var, el0Var2, el0Var3};
    }

    public static el0 valueOf(String str) {
        return (el0) Enum.valueOf(el0.class, str);
    }

    public static el0[] values() {
        return (el0[]) o.clone();
    }
}
