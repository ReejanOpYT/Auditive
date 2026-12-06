package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k93 {
    public static final k93 i;
    public static final k93 m;
    public static final /* synthetic */ k93[] n;

    static {
        k93 k93Var = new k93("DIRECT_TRACK", 0);
        i = k93Var;
        k93 k93Var2 = new k93("MMAP", 1);
        m = k93Var2;
        n = new k93[]{k93Var, k93Var2};
    }

    public static k93 valueOf(String str) {
        return (k93) Enum.valueOf(k93.class, str);
    }

    public static k93[] values() {
        return (k93[]) n.clone();
    }
}
