package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jn7 {
    public static final jn7 i;
    public static final jn7 m;
    public static final /* synthetic */ jn7[] n;

    static {
        jn7 jn7Var = new jn7("Lsq2", 0);
        i = jn7Var;
        jn7 jn7Var2 = new jn7("Impulse", 1);
        m = jn7Var2;
        n = new jn7[]{jn7Var, jn7Var2};
    }

    public static jn7 valueOf(String str) {
        return (jn7) Enum.valueOf(jn7.class, str);
    }

    public static jn7[] values() {
        return (jn7[]) n.clone();
    }
}
