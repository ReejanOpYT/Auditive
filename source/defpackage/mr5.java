package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mr5 {
    public static final mr5 i;
    public static final mr5 m;
    public static final mr5 n;
    public static final mr5 o;
    public static final mr5 p;
    public static final mr5 q;
    public static final /* synthetic */ mr5[] r;

    static {
        mr5 mr5Var = new mr5("ShutDown", 0);
        i = mr5Var;
        mr5 mr5Var2 = new mr5("ShuttingDown", 1);
        m = mr5Var2;
        mr5 mr5Var3 = new mr5("Inactive", 2);
        n = mr5Var3;
        mr5 mr5Var4 = new mr5("InactivePendingWork", 3);
        o = mr5Var4;
        mr5 mr5Var5 = new mr5("Idle", 4);
        p = mr5Var5;
        mr5 mr5Var6 = new mr5("PendingWork", 5);
        q = mr5Var6;
        r = new mr5[]{mr5Var, mr5Var2, mr5Var3, mr5Var4, mr5Var5, mr5Var6};
    }

    public static mr5 valueOf(String str) {
        return (mr5) Enum.valueOf(mr5.class, str);
    }

    public static mr5[] values() {
        return (mr5[]) r.clone();
    }
}
