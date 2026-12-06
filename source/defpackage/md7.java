package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class md7 {
    public static final md7 i;
    public static final md7 m;
    public static final md7 n;
    public static final /* synthetic */ md7[] o;

    static {
        md7 md7Var = new md7("NOT_DOWNLOADED", 0);
        i = md7Var;
        md7 md7Var2 = new md7("DOWNLOADING", 1);
        m = md7Var2;
        md7 md7Var3 = new md7("DOWNLOADED", 2);
        n = md7Var3;
        o = new md7[]{md7Var, md7Var2, md7Var3};
    }

    public static md7 valueOf(String str) {
        return (md7) Enum.valueOf(md7.class, str);
    }

    public static md7[] values() {
        return (md7[]) o.clone();
    }
}
