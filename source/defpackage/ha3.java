package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ha3 {
    public static final ha3 i;
    public static final ha3 m;
    public static final ha3 n;
    public static final ha3 o;
    public static final ha3 p;
    public static final ha3 q;
    public static final /* synthetic */ ha3[] r;

    static {
        ha3 ha3Var = new ha3("SPEAKER", 0);
        i = ha3Var;
        ha3 ha3Var2 = new ha3("WIRED", 1);
        m = ha3Var2;
        ha3 ha3Var3 = new ha3("BLUETOOTH", 2);
        n = ha3Var3;
        ha3 ha3Var4 = new ha3("USB", 3);
        o = ha3Var4;
        ha3 ha3Var5 = new ha3("OTHER", 4);
        p = ha3Var5;
        ha3 ha3Var6 = new ha3("UNKNOWN", 5);
        q = ha3Var6;
        r = new ha3[]{ha3Var, ha3Var2, ha3Var3, ha3Var4, ha3Var5, ha3Var6};
    }

    public static ha3 valueOf(String str) {
        return (ha3) Enum.valueOf(ha3.class, str);
    }

    public static ha3[] values() {
        return (ha3[]) r.clone();
    }
}
