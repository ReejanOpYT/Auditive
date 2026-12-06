package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hh5 {
    public static final hh5 i;
    public static final hh5 m;
    public static final hh5 n;
    public static final /* synthetic */ hh5[] o;

    static {
        hh5 hh5Var = new hh5("Initial", 0);
        i = hh5Var;
        hh5 hh5Var2 = new hh5("Main", 1);
        m = hh5Var2;
        hh5 hh5Var3 = new hh5("Final", 2);
        n = hh5Var3;
        o = new hh5[]{hh5Var, hh5Var2, hh5Var3};
    }

    public static hh5 valueOf(String str) {
        return (hh5) Enum.valueOf(hh5.class, str);
    }

    public static hh5[] values() {
        return (hh5[]) o.clone();
    }
}
