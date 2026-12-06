package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qa7 {
    public static final qa7 i;
    public static final qa7 m;
    public static final qa7 n;
    public static final /* synthetic */ qa7[] o;

    static {
        qa7 qa7Var = new qa7("On", 0);
        i = qa7Var;
        qa7 qa7Var2 = new qa7("Off", 1);
        m = qa7Var2;
        qa7 qa7Var3 = new qa7("Indeterminate", 2);
        n = qa7Var3;
        o = new qa7[]{qa7Var, qa7Var2, qa7Var3};
    }

    public static qa7 valueOf(String str) {
        return (qa7) Enum.valueOf(qa7.class, str);
    }

    public static qa7[] values() {
        return (qa7[]) o.clone();
    }
}
