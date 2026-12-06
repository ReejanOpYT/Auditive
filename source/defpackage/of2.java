package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class of2 {
    public static final of2 i;
    public static final of2 m;
    public static final of2 n;
    public static final /* synthetic */ of2[] o;

    static {
        of2 of2Var = new of2("NOW_PLAYING", 0);
        i = of2Var;
        of2 of2Var2 = new of2("LYRICS", 1);
        m = of2Var2;
        of2 of2Var3 = new of2("QUEUE", 2);
        n = of2Var3;
        o = new of2[]{of2Var, of2Var2, of2Var3};
    }

    public static of2 valueOf(String str) {
        return (of2) Enum.valueOf(of2.class, str);
    }

    public static of2[] values() {
        return (of2[]) o.clone();
    }
}
