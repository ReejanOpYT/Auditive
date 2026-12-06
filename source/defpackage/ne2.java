package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ne2 {
    public static final ne2 i;
    public static final ne2 m;
    public static final ne2 n;
    public static final ne2 o;
    public static final ne2 p;
    public static final /* synthetic */ ne2[] q;

    static {
        ne2 ne2Var = new ne2("ON_CONFIGURE", 0);
        i = ne2Var;
        ne2 ne2Var2 = new ne2("ON_CREATE", 1);
        m = ne2Var2;
        ne2 ne2Var3 = new ne2("ON_UPGRADE", 2);
        n = ne2Var3;
        ne2 ne2Var4 = new ne2("ON_DOWNGRADE", 3);
        o = ne2Var4;
        ne2 ne2Var5 = new ne2("ON_OPEN", 4);
        p = ne2Var5;
        q = new ne2[]{ne2Var, ne2Var2, ne2Var3, ne2Var4, ne2Var5};
    }

    public static ne2 valueOf(String str) {
        return (ne2) Enum.valueOf(ne2.class, str);
    }

    public static ne2[] values() {
        return (ne2[]) q.clone();
    }
}
