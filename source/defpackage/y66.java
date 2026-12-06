package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y66 {
    public static final y66 i;
    public static final y66 m;
    public static final /* synthetic */ y66[] n;

    static {
        y66 y66Var = new y66("Inherit", 0);
        i = y66Var;
        y66 y66Var2 = new y66("SecureOn", 1);
        m = y66Var2;
        n = new y66[]{y66Var, y66Var2, new y66("SecureOff", 2)};
    }

    public static y66 valueOf(String str) {
        return (y66) Enum.valueOf(y66.class, str);
    }

    public static y66[] values() {
        return (y66[]) n.clone();
    }
}
