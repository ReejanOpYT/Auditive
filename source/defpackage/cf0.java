package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cf0 {
    public static final cf0 i;
    public static final cf0 m;
    public static final /* synthetic */ cf0[] n;

    static {
        cf0 cf0Var = new cf0("CROP", 0);
        i = cf0Var;
        cf0 cf0Var2 = new cf0("FIT_PORTRAIT", 1);
        m = cf0Var2;
        n = new cf0[]{cf0Var, cf0Var2};
    }

    public static cf0 valueOf(String str) {
        return (cf0) Enum.valueOf(cf0.class, str);
    }

    public static cf0[] values() {
        return (cf0[]) n.clone();
    }
}
