package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x86 {
    public static final x86 i;
    public static final x86 m;
    public static final x86 n;
    public static final /* synthetic */ x86[] o;

    static {
        x86 x86Var = new x86("Left", 0);
        i = x86Var;
        x86 x86Var2 = new x86("Middle", 1);
        m = x86Var2;
        x86 x86Var3 = new x86("Right", 2);
        n = x86Var3;
        o = new x86[]{x86Var, x86Var2, x86Var3};
    }

    public static x86 valueOf(String str) {
        return (x86) Enum.valueOf(x86.class, str);
    }

    public static x86[] values() {
        return (x86[]) o.clone();
    }
}
