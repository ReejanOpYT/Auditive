package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vz0 {
    public static final vz0 i;
    public static final vz0 m;
    public static final vz0 n;
    public static final /* synthetic */ vz0[] o;

    static {
        vz0 vz0Var = new vz0("COROUTINE_SUSPENDED", 0);
        i = vz0Var;
        vz0 vz0Var2 = new vz0("UNDECIDED", 1);
        m = vz0Var2;
        vz0 vz0Var3 = new vz0("RESUMED", 2);
        n = vz0Var3;
        o = new vz0[]{vz0Var, vz0Var2, vz0Var3};
    }

    public static vz0 valueOf(String str) {
        return (vz0) Enum.valueOf(vz0.class, str);
    }

    public static vz0[] values() {
        return (vz0[]) o.clone();
    }
}
