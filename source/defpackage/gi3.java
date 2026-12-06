package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gi3 {
    public static final gi3 i;
    public static final gi3 m;
    public static final gi3 n;
    public static final gi3 o;
    public static final gi3 p;
    public static final /* synthetic */ gi3[] q;

    static {
        gi3 gi3Var = new gi3("Measuring", 0);
        i = gi3Var;
        gi3 gi3Var2 = new gi3("LookaheadMeasuring", 1);
        m = gi3Var2;
        gi3 gi3Var3 = new gi3("LayingOut", 2);
        n = gi3Var3;
        gi3 gi3Var4 = new gi3("LookaheadLayingOut", 3);
        o = gi3Var4;
        gi3 gi3Var5 = new gi3("Idle", 4);
        p = gi3Var5;
        q = new gi3[]{gi3Var, gi3Var2, gi3Var3, gi3Var4, gi3Var5};
    }

    public static gi3 valueOf(String str) {
        return (gi3) Enum.valueOf(gi3.class, str);
    }

    public static gi3[] values() {
        return (gi3[]) q.clone();
    }
}
