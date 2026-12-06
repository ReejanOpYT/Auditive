package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class um4 {
    public static final um4 i;
    public static final /* synthetic */ um4[] m;

    static {
        um4 um4Var = new um4("Default", 0);
        i = um4Var;
        m = new um4[]{um4Var, new um4("UserInput", 1), new um4("PreventUserInput", 2)};
    }

    public static um4 valueOf(String str) {
        return (um4) Enum.valueOf(um4.class, str);
    }

    public static um4[] values() {
        return (um4[]) m.clone();
    }
}
