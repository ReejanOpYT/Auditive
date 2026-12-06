package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jb3 {
    public static final jb3 i;
    public static final jb3 m;
    public static final jb3 n;
    public static final jb3 o;
    public static final /* synthetic */ jb3[] p;

    static {
        jb3 jb3Var = new jb3("LookaheadMeasurement", 0);
        i = jb3Var;
        jb3 jb3Var2 = new jb3("LookaheadPlacement", 1);
        m = jb3Var2;
        jb3 jb3Var3 = new jb3("Measurement", 2);
        n = jb3Var3;
        jb3 jb3Var4 = new jb3("Placement", 3);
        o = jb3Var4;
        p = new jb3[]{jb3Var, jb3Var2, jb3Var3, jb3Var4};
    }

    public static jb3 valueOf(String str) {
        return (jb3) Enum.valueOf(jb3.class, str);
    }

    public static jb3[] values() {
        return (jb3[]) p.clone();
    }
}
