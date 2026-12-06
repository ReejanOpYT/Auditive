package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class he1 {
    public static final he1 i;
    public static final he1 m;
    public static final he1 n;
    public static final /* synthetic */ he1[] o;

    static {
        he1 he1Var = new he1("Vertical", 0);
        i = he1Var;
        he1 he1Var2 = new he1("Horizontal", 1);
        m = he1Var2;
        he1 he1Var3 = new he1("Both", 2);
        n = he1Var3;
        o = new he1[]{he1Var, he1Var2, he1Var3};
    }

    public static he1 valueOf(String str) {
        return (he1) Enum.valueOf(he1.class, str);
    }

    public static he1[] values() {
        return (he1[]) o.clone();
    }
}
