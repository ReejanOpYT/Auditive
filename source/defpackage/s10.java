package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s10 {
    public static final s10 i;
    public static final s10 m;
    public static final /* synthetic */ s10[] n;

    static {
        s10 s10Var = new s10("EXPONENTIAL", 0);
        i = s10Var;
        s10 s10Var2 = new s10("LINEAR", 1);
        m = s10Var2;
        n = new s10[]{s10Var, s10Var2};
    }

    public static s10 valueOf(String str) {
        return (s10) Enum.valueOf(s10.class, str);
    }

    public static s10[] values() {
        return (s10[]) n.clone();
    }
}
