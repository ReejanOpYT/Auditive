package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class st7 {
    public static final st7 i;
    public static final st7 m;
    public static final st7 n;
    public static final /* synthetic */ st7[] o;

    static {
        st7 st7Var = new st7("COMPACT", 0);
        i = st7Var;
        st7 st7Var2 = new st7("MEDIUM", 1);
        m = st7Var2;
        st7 st7Var3 = new st7("EXPANDED", 2);
        n = st7Var3;
        o = new st7[]{st7Var, st7Var2, st7Var3};
    }

    public static st7 valueOf(String str) {
        return (st7) Enum.valueOf(st7.class, str);
    }

    public static st7[] values() {
        return (st7[]) o.clone();
    }
}
