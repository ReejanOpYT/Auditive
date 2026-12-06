package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pz4 {
    public static final pz4 i;
    public static final pz4 m;
    public static final /* synthetic */ pz4[] n;

    static {
        pz4 pz4Var = new pz4("Vertical", 0);
        i = pz4Var;
        pz4 pz4Var2 = new pz4("Horizontal", 1);
        m = pz4Var2;
        n = new pz4[]{pz4Var, pz4Var2};
    }

    public static pz4 valueOf(String str) {
        return (pz4) Enum.valueOf(pz4.class, str);
    }

    public static pz4[] values() {
        return (pz4[]) n.clone();
    }
}
