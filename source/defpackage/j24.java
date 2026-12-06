package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j24 {
    public static final j24 i;
    public static final j24 m;
    public static final /* synthetic */ j24[] n;

    static {
        j24 j24Var = new j24("Width", 0);
        i = j24Var;
        j24 j24Var2 = new j24("Height", 1);
        m = j24Var2;
        n = new j24[]{j24Var, j24Var2};
    }

    public static j24 valueOf(String str) {
        return (j24) Enum.valueOf(j24.class, str);
    }

    public static j24[] values() {
        return (j24[]) n.clone();
    }
}
