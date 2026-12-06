package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ow0 {
    public static final ow0 i;
    public static final ow0 m;
    public static final /* synthetic */ ow0[] n;

    static {
        ow0 ow0Var = new ow0("VIEW_APPEAR", 0);
        i = ow0Var;
        ow0 ow0Var2 = new ow0("VIEW_DISAPPEAR", 1);
        m = ow0Var2;
        n = new ow0[]{ow0Var, ow0Var2};
    }

    public static ow0 valueOf(String str) {
        return (ow0) Enum.valueOf(ow0.class, str);
    }

    public static ow0[] values() {
        return (ow0[]) n.clone();
    }
}
