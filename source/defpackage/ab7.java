package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ab7 {
    public static final ab7 i;
    public static final ab7 m;
    public static final ab7 n;
    public static final /* synthetic */ ab7[] o;

    static {
        ab7 ab7Var = new ab7("Uninitialized", 0);
        i = ab7Var;
        ab7 ab7Var2 = new ab7("Detached", 1);
        m = ab7Var2;
        ab7 ab7Var3 = new ab7("Attached", 2);
        n = ab7Var3;
        o = new ab7[]{ab7Var, ab7Var2, ab7Var3};
    }

    public static ab7 valueOf(String str) {
        return (ab7) Enum.valueOf(ab7.class, str);
    }

    public static ab7[] values() {
        return (ab7[]) o.clone();
    }
}
