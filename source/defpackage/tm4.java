package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tm4 {
    public static final tm4 i;
    public static final tm4 m;
    public static final tm4 n;
    public static final /* synthetic */ tm4[] o;

    static {
        tm4 tm4Var = new tm4("Default", 0);
        i = tm4Var;
        tm4 tm4Var2 = new tm4("UserInput", 1);
        m = tm4Var2;
        tm4 tm4Var3 = new tm4("PreventUserInput", 2);
        n = tm4Var3;
        o = new tm4[]{tm4Var, tm4Var2, tm4Var3};
    }

    public static tm4 valueOf(String str) {
        return (tm4) Enum.valueOf(tm4.class, str);
    }

    public static tm4[] values() {
        return (tm4[]) o.clone();
    }
}
