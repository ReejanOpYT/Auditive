package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gf3 {
    public static final gf3 i;
    public static final /* synthetic */ gf3[] m;

    static {
        gf3 gf3Var = new gf3("INVARIANT", 0);
        i = gf3Var;
        m = new gf3[]{gf3Var, new gf3("IN", 1), new gf3("OUT", 2)};
    }

    public static gf3 valueOf(String str) {
        return (gf3) Enum.valueOf(gf3.class, str);
    }

    public static gf3[] values() {
        return (gf3[]) m.clone();
    }
}
