package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sh5 {
    public static final sh5 i;
    public static final sh5 m;
    public static final sh5 n;
    public static final /* synthetic */ sh5[] o;

    static {
        sh5 sh5Var = new sh5("Unknown", 0);
        i = sh5Var;
        sh5 sh5Var2 = new sh5("Dispatching", 1);
        m = sh5Var2;
        sh5 sh5Var3 = new sh5("NotDispatching", 2);
        n = sh5Var3;
        o = new sh5[]{sh5Var, sh5Var2, sh5Var3};
    }

    public static sh5 valueOf(String str) {
        return (sh5) Enum.valueOf(sh5.class, str);
    }

    public static sh5[] values() {
        return (sh5[]) o.clone();
    }
}
