package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sz0 {
    public static final sz0 i;
    public static final sz0 m;
    public static final sz0 n;
    public static final sz0 o;
    public static final sz0 p;
    public static final /* synthetic */ sz0[] q;

    static {
        sz0 sz0Var = new sz0("CPU_ACQUIRED", 0);
        i = sz0Var;
        sz0 sz0Var2 = new sz0("BLOCKING", 1);
        m = sz0Var2;
        sz0 sz0Var3 = new sz0("PARKING", 2);
        n = sz0Var3;
        sz0 sz0Var4 = new sz0("DORMANT", 3);
        o = sz0Var4;
        sz0 sz0Var5 = new sz0("TERMINATED", 4);
        p = sz0Var5;
        q = new sz0[]{sz0Var, sz0Var2, sz0Var3, sz0Var4, sz0Var5};
    }

    public static sz0 valueOf(String str) {
        return (sz0) Enum.valueOf(sz0.class, str);
    }

    public static sz0[] values() {
        return (sz0[]) q.clone();
    }
}
