package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class i24 {
    public static final i24 i;
    public static final i24 m;
    public static final /* synthetic */ i24[] n;

    static {
        i24 i24Var = new i24("Min", 0);
        i = i24Var;
        i24 i24Var2 = new i24("Max", 1);
        m = i24Var2;
        n = new i24[]{i24Var, i24Var2};
    }

    public static i24 valueOf(String str) {
        return (i24) Enum.valueOf(i24.class, str);
    }

    public static i24[] values() {
        return (i24[]) n.clone();
    }
}
