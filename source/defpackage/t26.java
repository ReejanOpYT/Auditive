package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t26 {
    public static final t26 i;
    public static final t26 m;
    public static final t26 n;
    public static final /* synthetic */ t26[] o;

    static {
        t26 t26Var = new t26("NETWORK_UNMETERED", 0);
        i = t26Var;
        t26 t26Var2 = new t26("DEVICE_IDLE", 1);
        m = t26Var2;
        t26 t26Var3 = new t26("DEVICE_CHARGING", 2);
        n = t26Var3;
        o = new t26[]{t26Var, t26Var2, t26Var3};
    }

    public static t26 valueOf(String str) {
        return (t26) Enum.valueOf(t26.class, str);
    }

    public static t26[] values() {
        return (t26[]) o.clone();
    }
}
