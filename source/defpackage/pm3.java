package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pm3 {
    public static final pm3 i;
    public static final pm3 m;
    public static final pm3 n;
    public static final pm3 o;
    public static final pm3 p;
    public static final /* synthetic */ pm3[] q;

    static {
        pm3 pm3Var = new pm3("DESTROYED", 0);
        i = pm3Var;
        pm3 pm3Var2 = new pm3("INITIALIZED", 1);
        m = pm3Var2;
        pm3 pm3Var3 = new pm3("CREATED", 2);
        n = pm3Var3;
        pm3 pm3Var4 = new pm3("STARTED", 3);
        o = pm3Var4;
        pm3 pm3Var5 = new pm3("RESUMED", 4);
        p = pm3Var5;
        q = new pm3[]{pm3Var, pm3Var2, pm3Var3, pm3Var4, pm3Var5};
    }

    public static pm3 valueOf(String str) {
        return (pm3) Enum.valueOf(pm3.class, str);
    }

    public static pm3[] values() {
        return (pm3[]) q.clone();
    }
}
