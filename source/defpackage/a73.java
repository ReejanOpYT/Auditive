package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a73 {
    public static final a73 i;
    public static final a73 m;
    public static final a73 n;
    public static final /* synthetic */ a73[] o;

    static {
        a73 a73Var = new a73("Focused", 0);
        i = a73Var;
        a73 a73Var2 = new a73("UnfocusedEmpty", 1);
        m = a73Var2;
        a73 a73Var3 = new a73("UnfocusedNotEmpty", 2);
        n = a73Var3;
        o = new a73[]{a73Var, a73Var2, a73Var3};
    }

    public static a73 valueOf(String str) {
        return (a73) Enum.valueOf(a73.class, str);
    }

    public static a73[] values() {
        return (a73[]) o.clone();
    }
}
