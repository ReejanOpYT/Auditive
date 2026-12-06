package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cl2 {
    public static final cl2 i;
    public static final cl2 m;
    public static final /* synthetic */ cl2[] n;

    static {
        cl2 cl2Var = new cl2("POPULAR", 0);
        i = cl2Var;
        cl2 cl2Var2 = new cl2("NEWEST", 1);
        cl2 cl2Var3 = new cl2("AZ", 2);
        m = cl2Var3;
        n = new cl2[]{cl2Var, cl2Var2, cl2Var3};
    }

    public static cl2 valueOf(String str) {
        return (cl2) Enum.valueOf(cl2.class, str);
    }

    public static cl2[] values() {
        return (cl2[]) n.clone();
    }
}
