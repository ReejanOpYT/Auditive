package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b11 {
    public static final b11 i;
    public static final b11 m;
    public static final /* synthetic */ b11[] n;

    static {
        b11 b11Var = new b11("Placeholder", 0);
        i = b11Var;
        b11 b11Var2 = new b11("ExpiredSignature", 1);
        m = b11Var2;
        n = new b11[]{b11Var, b11Var2};
    }

    public static b11 valueOf(String str) {
        return (b11) Enum.valueOf(b11.class, str);
    }

    public static b11[] values() {
        return (b11[]) n.clone();
    }
}
