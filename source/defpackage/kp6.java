package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kp6 {
    public static final kp6 i;
    public static final kp6 m;
    public static final /* synthetic */ kp6[] n;

    static {
        kp6 kp6Var = new kp6("Dismissed", 0);
        i = kp6Var;
        kp6 kp6Var2 = new kp6("ActionPerformed", 1);
        m = kp6Var2;
        n = new kp6[]{kp6Var, kp6Var2};
    }

    public static kp6 valueOf(String str) {
        return (kp6) Enum.valueOf(kp6.class, str);
    }

    public static kp6[] values() {
        return (kp6[]) n.clone();
    }
}
