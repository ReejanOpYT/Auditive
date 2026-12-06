package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z93 {
    public static final z93 i;
    public static final z93 m;
    public static final z93 n;
    public static final z93 o;
    public static final z93 p;
    public static final z93 q;
    public static final z93 r;
    public static final /* synthetic */ z93[] s;

    static {
        z93 z93Var = new z93("AVAILABLE", 0);
        i = z93Var;
        z93 z93Var2 = new z93("ACTIVE", 1);
        m = z93Var2;
        z93 z93Var3 = new z93("CHECKING", 2);
        n = z93Var3;
        z93 z93Var4 = new z93("BLUETOOTH", 3);
        z93 z93Var5 = new z93("USB", 4);
        z93 z93Var6 = new z93("EXCLUSIVE_REFUSED", 5);
        o = z93Var6;
        z93 z93Var7 = new z93("NO_AAUDIO", 6);
        p = z93Var7;
        z93 z93Var8 = new z93("ANDROID_TOO_OLD", 7);
        z93 z93Var9 = new z93("NATIVE_MISSING", 8);
        q = z93Var9;
        z93 z93Var10 = new z93("MIXED_BY_ANDROID", 9);
        r = z93Var10;
        s = new z93[]{z93Var, z93Var2, z93Var3, z93Var4, z93Var5, z93Var6, z93Var7, z93Var8, z93Var9, z93Var10};
    }

    public static z93 valueOf(String str) {
        return (z93) Enum.valueOf(z93.class, str);
    }

    public static z93[] values() {
        return (z93[]) s.clone();
    }
}
