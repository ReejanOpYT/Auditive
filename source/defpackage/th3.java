package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class th3 {
    public static final th3 i;
    public static final th3 m;
    public static final /* synthetic */ th3[] n;

    static {
        th3 th3Var = new th3("Ltr", 0);
        i = th3Var;
        th3 th3Var2 = new th3("Rtl", 1);
        m = th3Var2;
        n = new th3[]{th3Var, th3Var2};
    }

    public static th3 valueOf(String str) {
        return (th3) Enum.valueOf(th3.class, str);
    }

    public static th3[] values() {
        return (th3[]) n.clone();
    }
}
