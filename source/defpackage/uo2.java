package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uo2 {
    public static final uo2 i;
    public static final uo2 m;
    public static final uo2 n;
    public static final /* synthetic */ uo2[] o;

    static {
        uo2 uo2Var = new uo2("Cursor", 0);
        i = uo2Var;
        uo2 uo2Var2 = new uo2("SelectionStart", 1);
        m = uo2Var2;
        uo2 uo2Var3 = new uo2("SelectionEnd", 2);
        n = uo2Var3;
        o = new uo2[]{uo2Var, uo2Var2, uo2Var3};
    }

    public static uo2 valueOf(String str) {
        return (uo2) Enum.valueOf(uo2.class, str);
    }

    public static uo2[] values() {
        return (uo2[]) o.clone();
    }
}
