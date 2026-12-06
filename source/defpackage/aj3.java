package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aj3 {
    public static final aj3 i;
    public static final /* synthetic */ aj3[] m;

    static {
        aj3 aj3Var = new aj3("Horizontal", 0);
        i = aj3Var;
        m = new aj3[]{aj3Var, new aj3("Vertical", 1)};
    }

    public static aj3 valueOf(String str) {
        return (aj3) Enum.valueOf(aj3.class, str);
    }

    public static aj3[] values() {
        return (aj3[]) m.clone();
    }
}
