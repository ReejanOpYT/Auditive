package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sn6 {
    public static final sn6 i;
    public static final sn6 m;
    public static final /* synthetic */ sn6[] n;

    static {
        sn6 sn6Var = new sn6("THUMB", 0);
        i = sn6Var;
        sn6 sn6Var2 = new sn6("TRACK", 1);
        m = sn6Var2;
        n = new sn6[]{sn6Var, sn6Var2};
    }

    public static sn6 valueOf(String str) {
        return (sn6) Enum.valueOf(sn6.class, str);
    }

    public static sn6[] values() {
        return (sn6[]) n.clone();
    }
}
