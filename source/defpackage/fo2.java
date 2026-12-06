package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fo2 {
    public static final fo2 i;
    public static final fo2 m;
    public static final fo2 n;
    public static final fo2 o;
    public static final /* synthetic */ fo2[] p;

    static {
        fo2 fo2Var = new fo2("SINGLE", 0);
        i = fo2Var;
        fo2 fo2Var2 = new fo2("TOP", 1);
        m = fo2Var2;
        fo2 fo2Var3 = new fo2("MIDDLE", 2);
        n = fo2Var3;
        fo2 fo2Var4 = new fo2("BOTTOM", 3);
        o = fo2Var4;
        p = new fo2[]{fo2Var, fo2Var2, fo2Var3, fo2Var4};
    }

    public static fo2 valueOf(String str) {
        return (fo2) Enum.valueOf(fo2.class, str);
    }

    public static fo2[] values() {
        return (fo2[]) p.clone();
    }
}
