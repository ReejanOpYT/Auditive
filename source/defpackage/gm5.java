package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gm5 {
    public static final gm5 i;
    public static final /* synthetic */ gm5[] m;

    static {
        gm5 gm5Var = new gm5("DEFAULT", 0);
        i = gm5Var;
        m = new gm5[]{gm5Var, new gm5("SIGNED", 1), new gm5("FIXED", 2)};
    }

    public static gm5 valueOf(String str) {
        return (gm5) Enum.valueOf(gm5.class, str);
    }

    public static gm5[] values() {
        return (gm5[]) m.clone();
    }
}
