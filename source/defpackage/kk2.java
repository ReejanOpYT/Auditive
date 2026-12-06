package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kk2 {
    public static final kk2 i;
    public static final kk2 m;
    public static final kk2 n;
    public static final kk2 o;
    public static final kk2 p;
    public static final kk2 q;
    public static final kk2 r;
    public static final /* synthetic */ kk2[] s;

    static {
        kk2 kk2Var = new kk2("GET_MEMOIZED_IS_INITIALIZED", 0);
        i = kk2Var;
        kk2 kk2Var2 = new kk2("SET_MEMOIZED_IS_INITIALIZED", 1);
        m = kk2Var2;
        kk2 kk2Var3 = new kk2("BUILD_MESSAGE_INFO", 2);
        n = kk2Var3;
        kk2 kk2Var4 = new kk2("NEW_MUTABLE_INSTANCE", 3);
        o = kk2Var4;
        kk2 kk2Var5 = new kk2("NEW_BUILDER", 4);
        p = kk2Var5;
        kk2 kk2Var6 = new kk2("GET_DEFAULT_INSTANCE", 5);
        q = kk2Var6;
        kk2 kk2Var7 = new kk2("GET_PARSER", 6);
        r = kk2Var7;
        s = new kk2[]{kk2Var, kk2Var2, kk2Var3, kk2Var4, kk2Var5, kk2Var6, kk2Var7};
    }

    public static kk2 valueOf(String str) {
        return (kk2) Enum.valueOf(kk2.class, str);
    }

    public static kk2[] values() {
        return (kk2[]) s.clone();
    }
}
