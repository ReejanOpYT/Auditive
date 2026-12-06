package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tf7 {
    public static final tf7 i;
    public static final tf7 m;
    public static final tf7 n;
    public static final /* synthetic */ tf7[] o;

    static {
        tf7 tf7Var = new tf7("ContinueTraversal", 0);
        i = tf7Var;
        tf7 tf7Var2 = new tf7("SkipSubtreeAndContinueTraversal", 1);
        m = tf7Var2;
        tf7 tf7Var3 = new tf7("CancelTraversal", 2);
        n = tf7Var3;
        o = new tf7[]{tf7Var, tf7Var2, tf7Var3};
    }

    public static tf7 valueOf(String str) {
        return (tf7) Enum.valueOf(tf7.class, str);
    }

    public static tf7[] values() {
        return (tf7[]) o.clone();
    }
}
