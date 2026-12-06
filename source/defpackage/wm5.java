package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wm5 {
    public static final wm5 i;
    public static final wm5 m;
    public static final wm5 n;
    public static final /* synthetic */ wm5[] o;

    static {
        wm5 wm5Var = new wm5("SOCKS", 0);
        i = wm5Var;
        wm5 wm5Var2 = new wm5("HTTP", 1);
        m = wm5Var2;
        wm5 wm5Var3 = new wm5("UNKNOWN", 2);
        n = wm5Var3;
        o = new wm5[]{wm5Var, wm5Var2, wm5Var3};
    }

    public static wm5 valueOf(String str) {
        return (wm5) Enum.valueOf(wm5.class, str);
    }

    public static wm5[] values() {
        return (wm5[]) o.clone();
    }
}
