package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xz0 {
    public static final xz0 i;
    public static final xz0 m;
    public static final xz0 n;
    public static final xz0 o;
    public static final /* synthetic */ xz0[] p;

    static {
        xz0 xz0Var = new xz0("DEFAULT", 0);
        i = xz0Var;
        xz0 xz0Var2 = new xz0("LAZY", 1);
        m = xz0Var2;
        xz0 xz0Var3 = new xz0("ATOMIC", 2);
        n = xz0Var3;
        xz0 xz0Var4 = new xz0("UNDISPATCHED", 3);
        o = xz0Var4;
        p = new xz0[]{xz0Var, xz0Var2, xz0Var3, xz0Var4};
    }

    public static xz0 valueOf(String str) {
        return (xz0) Enum.valueOf(xz0.class, str);
    }

    public static xz0[] values() {
        return (xz0[]) p.clone();
    }
}
