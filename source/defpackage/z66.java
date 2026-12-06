package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z66 {
    public static final z66 i;
    public static final z66 m;
    public static final /* synthetic */ z66[] n;

    static {
        z66 z66Var = new z66("REWIND", 0);
        i = z66Var;
        z66 z66Var2 = new z66("FORWARD", 1);
        m = z66Var2;
        n = new z66[]{z66Var, z66Var2};
    }

    public static z66 valueOf(String str) {
        return (z66) Enum.valueOf(z66.class, str);
    }

    public static z66[] values() {
        return (z66[]) n.clone();
    }
}
