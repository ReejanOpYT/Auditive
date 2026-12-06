package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o55 {
    public static final o55 i;
    public static final o55 m;
    public static final o55 n;
    public static final o55 o;
    public static final o55 p;
    public static final o55 q;
    public static final o55 r;
    public static final /* synthetic */ o55[] s;

    static {
        o55 o55Var = new o55("Invalid", 0);
        i = o55Var;
        o55 o55Var2 = new o55("Cancelled", 1);
        m = o55Var2;
        o55 o55Var3 = new o55("InitialPending", 2);
        n = o55Var3;
        o55 o55Var4 = new o55("RecomposePending", 3);
        o = o55Var4;
        o55 o55Var5 = new o55("Recomposing", 4);
        p = o55Var5;
        o55 o55Var6 = new o55("ApplyPending", 5);
        q = o55Var6;
        o55 o55Var7 = new o55("Applied", 6);
        r = o55Var7;
        s = new o55[]{o55Var, o55Var2, o55Var3, o55Var4, o55Var5, o55Var6, o55Var7};
    }

    public static o55 valueOf(String str) {
        return (o55) Enum.valueOf(o55.class, str);
    }

    public static o55[] values() {
        return (o55[]) s.clone();
    }
}
