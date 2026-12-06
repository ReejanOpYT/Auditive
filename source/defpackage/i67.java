package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class i67 {
    public static final i67 i;
    public static final i67 m;
    public static final i67 n;
    public static final i67 o;
    public static final /* synthetic */ i67[] p;

    static {
        i67 i67Var = new i67("StartInput", 0);
        i = i67Var;
        i67 i67Var2 = new i67("StopInput", 1);
        m = i67Var2;
        i67 i67Var3 = new i67("ShowKeyboard", 2);
        n = i67Var3;
        i67 i67Var4 = new i67("HideKeyboard", 3);
        o = i67Var4;
        p = new i67[]{i67Var, i67Var2, i67Var3, i67Var4};
    }

    public static i67 valueOf(String str) {
        return (i67) Enum.valueOf(i67.class, str);
    }

    public static i67[] values() {
        return (i67[]) p.clone();
    }
}
