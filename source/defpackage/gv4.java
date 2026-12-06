package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gv4 {
    public static final gv4 i;
    public static final gv4 m;
    public static final gv4 n;
    public static final /* synthetic */ gv4[] o;

    static {
        gv4 gv4Var = new gv4("NO_OP", 0);
        i = gv4Var;
        gv4 gv4Var2 = new gv4("ADD", 1);
        m = gv4Var2;
        gv4 gv4Var3 = new gv4("REMOVE", 2);
        n = gv4Var3;
        o = new gv4[]{gv4Var, gv4Var2, gv4Var3};
    }

    public static gv4 valueOf(String str) {
        return (gv4) Enum.valueOf(gv4.class, str);
    }

    public static gv4[] values() {
        return (gv4[]) o.clone();
    }
}
