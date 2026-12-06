package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ag4 {
    public static final ag4 i;
    public static final ag4 m;
    public static final ag4 n;
    public static final ag4 o;
    public static final ag4 p;
    public static final /* synthetic */ ag4[] q;

    static {
        ag4 ag4Var = new ag4("DefaultSpatial", 0);
        i = ag4Var;
        ag4 ag4Var2 = new ag4("FastSpatial", 1);
        m = ag4Var2;
        ag4 ag4Var3 = new ag4("SlowSpatial", 2);
        ag4 ag4Var4 = new ag4("DefaultEffects", 3);
        n = ag4Var4;
        ag4 ag4Var5 = new ag4("FastEffects", 4);
        o = ag4Var5;
        ag4 ag4Var6 = new ag4("SlowEffects", 5);
        p = ag4Var6;
        q = new ag4[]{ag4Var, ag4Var2, ag4Var3, ag4Var4, ag4Var5, ag4Var6};
    }

    public static ag4 valueOf(String str) {
        return (ag4) Enum.valueOf(ag4.class, str);
    }

    public static ag4[] values() {
        return (ag4[]) q.clone();
    }
}
