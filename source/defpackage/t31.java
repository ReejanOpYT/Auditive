package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t31 {
    public static final t31 i;
    public static final t31 m;
    public static final t31 n;
    public static final t31 o;
    public static final /* synthetic */ t31[] p;

    static {
        t31 t31Var = new t31("MEMORY_CACHE", 0);
        i = t31Var;
        t31 t31Var2 = new t31("MEMORY", 1);
        m = t31Var2;
        t31 t31Var3 = new t31("DISK", 2);
        n = t31Var3;
        t31 t31Var4 = new t31("NETWORK", 3);
        o = t31Var4;
        p = new t31[]{t31Var, t31Var2, t31Var3, t31Var4};
    }

    public static t31 valueOf(String str) {
        return (t31) Enum.valueOf(t31.class, str);
    }

    public static t31[] values() {
        return (t31[]) p.clone();
    }
}
