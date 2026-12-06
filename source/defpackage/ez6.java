package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ez6 {
    public static final ez6 i;
    public static final ez6 m;
    public static final ez6 n;
    public static final /* synthetic */ ez6[] o;

    static {
        ez6 ez6Var = new ez6("StartToEnd", 0);
        i = ez6Var;
        ez6 ez6Var2 = new ez6("EndToStart", 1);
        m = ez6Var2;
        ez6 ez6Var3 = new ez6("Settled", 2);
        n = ez6Var3;
        o = new ez6[]{ez6Var, ez6Var2, ez6Var3};
    }

    public static ez6 valueOf(String str) {
        return (ez6) Enum.valueOf(ez6.class, str);
    }

    public static ez6[] values() {
        return (ez6[]) o.clone();
    }
}
