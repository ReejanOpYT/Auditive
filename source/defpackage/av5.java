package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class av5 {
    public static final av5 i;
    public static final av5 m;
    public static final /* synthetic */ av5[] n;

    static {
        av5 av5Var = new av5("Restart", 0);
        i = av5Var;
        av5 av5Var2 = new av5("Reverse", 1);
        m = av5Var2;
        n = new av5[]{av5Var, av5Var2};
    }

    public static av5 valueOf(String str) {
        return (av5) Enum.valueOf(av5.class, str);
    }

    public static av5[] values() {
        return (av5[]) n.clone();
    }
}
