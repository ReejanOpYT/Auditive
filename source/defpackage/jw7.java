package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jw7 {
    public static final jw7 i;
    public static final jw7 m;
    public static final /* synthetic */ jw7[] n;

    static {
        jw7 jw7Var = new jw7("ARTIST", 0);
        i = jw7Var;
        jw7 jw7Var2 = new jw7("ALBUM", 1);
        m = jw7Var2;
        n = new jw7[]{jw7Var, jw7Var2};
    }

    public static jw7 valueOf(String str) {
        return (jw7) Enum.valueOf(jw7.class, str);
    }

    public static jw7[] values() {
        return (jw7[]) n.clone();
    }
}
