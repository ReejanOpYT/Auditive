package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class re7 {
    public static final re7 i;
    public static final re7 m;
    public static final /* synthetic */ re7[] n;

    static {
        re7 re7Var = new re7("DEFERRED", 0);
        i = re7Var;
        re7 re7Var2 = new re7("IMMEDIATE", 1);
        m = re7Var2;
        n = new re7[]{re7Var, re7Var2, new re7("EXCLUSIVE", 2)};
    }

    public static re7 valueOf(String str) {
        return (re7) Enum.valueOf(re7.class, str);
    }

    public static re7[] values() {
        return (re7[]) n.clone();
    }
}
