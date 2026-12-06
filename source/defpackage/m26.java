package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m26 {
    public static final m26 i;
    public static final m26 m;
    public static final /* synthetic */ m26[] n;

    static {
        m26 m26Var = new m26("FILL", 0);
        i = m26Var;
        m26 m26Var2 = new m26("FIT", 1);
        m = m26Var2;
        n = new m26[]{m26Var, m26Var2};
    }

    public static m26 valueOf(String str) {
        return (m26) Enum.valueOf(m26.class, str);
    }

    public static m26[] values() {
        return (m26[]) n.clone();
    }
}
