package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ru7 {
    public static final ru7 i;
    public static final ru7 m;
    public static final ru7 n;
    public static final ru7 o;
    public static final ru7 p;
    public static final ru7 q;
    public static final /* synthetic */ ru7[] r;

    static {
        ru7 ru7Var = new ru7("ENQUEUED", 0);
        i = ru7Var;
        ru7 ru7Var2 = new ru7("RUNNING", 1);
        m = ru7Var2;
        ru7 ru7Var3 = new ru7("SUCCEEDED", 2);
        n = ru7Var3;
        ru7 ru7Var4 = new ru7("FAILED", 3);
        o = ru7Var4;
        ru7 ru7Var5 = new ru7("BLOCKED", 4);
        p = ru7Var5;
        ru7 ru7Var6 = new ru7("CANCELLED", 5);
        q = ru7Var6;
        r = new ru7[]{ru7Var, ru7Var2, ru7Var3, ru7Var4, ru7Var5, ru7Var6};
    }

    public static ru7 valueOf(String str) {
        return (ru7) Enum.valueOf(ru7.class, str);
    }

    public static ru7[] values() {
        return (ru7[]) r.clone();
    }

    public final boolean a() {
        return this == n || this == o || this == q;
    }
}
