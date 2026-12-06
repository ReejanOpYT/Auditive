package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n93 {
    public static final n93 i;
    public static final n93 m;
    public static final n93 n;
    public static final /* synthetic */ n93[] o;

    static {
        n93 n93Var = new n93("ENGAGED", 0);
        i = n93Var;
        n93 n93Var2 = new n93("MIXED", 1);
        m = n93Var2;
        n93 n93Var3 = new n93("FAILED", 2);
        n = n93Var3;
        o = new n93[]{n93Var, n93Var2, n93Var3};
    }

    public static n93 valueOf(String str) {
        return (n93) Enum.valueOf(n93.class, str);
    }

    public static n93[] values() {
        return (n93[]) o.clone();
    }
}
