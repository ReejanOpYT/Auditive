package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ka2 {
    public static final ka2 i;
    public static final ka2 m;
    public static final ka2 n;
    public static final /* synthetic */ ka2[] o;

    static {
        ka2 ka2Var = new ka2("Active", 0);
        i = ka2Var;
        ka2 ka2Var2 = new ka2("ActiveParent", 1);
        m = ka2Var2;
        ka2 ka2Var3 = new ka2("Captured", 2);
        ka2 ka2Var4 = new ka2("Inactive", 3);
        n = ka2Var4;
        o = new ka2[]{ka2Var, ka2Var2, ka2Var3, ka2Var4};
    }

    public static ka2 valueOf(String str) {
        return (ka2) Enum.valueOf(ka2.class, str);
    }

    public static ka2[] values() {
        return (ka2[]) o.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        ed0.b();
        return false;
    }

    public final boolean b() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                ed0.b();
                return false;
            }
        }
        return true;
    }
}
