package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yh1 {
    public static final yh1 i;
    public static final yh1 m;
    public static final yh1 n;
    public static final yh1 o;
    public static final /* synthetic */ yh1[] p;

    static {
        yh1 yh1Var = new yh1("Up", 0);
        i = yh1Var;
        yh1 yh1Var2 = new yh1("Drag", 1);
        m = yh1Var2;
        yh1 yh1Var3 = new yh1("Timeout", 2);
        n = yh1Var3;
        yh1 yh1Var4 = new yh1("Cancel", 3);
        o = yh1Var4;
        p = new yh1[]{yh1Var, yh1Var2, yh1Var3, yh1Var4};
    }

    public static yh1 valueOf(String str) {
        return (yh1) Enum.valueOf(yh1.class, str);
    }

    public static yh1[] values() {
        return (yh1[]) p.clone();
    }
}
