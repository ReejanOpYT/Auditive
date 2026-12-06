package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bw5 {
    public static final bw5 i;
    public static final bw5 m;
    public static final bw5 n;
    public static final bw5 o;
    public static final bw5 p;
    public static final bw5 q;
    public static final bw5 r;
    public static final /* synthetic */ bw5[] s;

    static {
        bw5 bw5Var = new bw5("START", 0);
        i = bw5Var;
        bw5 bw5Var2 = new bw5("CANCELLED", 1);
        m = bw5Var2;
        bw5 bw5Var3 = new bw5("CACHE_HIT", 2);
        n = bw5Var3;
        bw5 bw5Var4 = new bw5("CACHE_MISS", 3);
        o = bw5Var4;
        bw5 bw5Var5 = new bw5("SUCCESS", 4);
        p = bw5Var5;
        bw5 bw5Var6 = new bw5("FAILED", 5);
        q = bw5Var6;
        bw5 bw5Var7 = new bw5("IGNORED_STALE", 6);
        r = bw5Var7;
        s = new bw5[]{bw5Var, bw5Var2, bw5Var3, bw5Var4, bw5Var5, bw5Var6, bw5Var7};
    }

    public static bw5 valueOf(String str) {
        return (bw5) Enum.valueOf(bw5.class, str);
    }

    public static bw5[] values() {
        return (bw5[]) s.clone();
    }
}
