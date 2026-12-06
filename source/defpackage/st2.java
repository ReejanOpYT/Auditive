package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class st2 {
    public static final st2 i;
    public static final st2 m;
    public static final st2 n;
    public static final st2 o;
    public static final st2 p;
    public static final st2 q;
    public static final /* synthetic */ st2[] r;

    static {
        st2 st2Var = new st2("RECENT", 0);
        i = st2Var;
        st2 st2Var2 = new st2("MOST_PLAYED", 1);
        m = st2Var2;
        st2 st2Var3 = new st2("LAST_7_DAYS", 2);
        n = st2Var3;
        st2 st2Var4 = new st2("LAST_30_DAYS", 3);
        o = st2Var4;
        st2 st2Var5 = new st2("TOP_ALBUMS", 4);
        p = st2Var5;
        st2 st2Var6 = new st2("TOP_ARTISTS", 5);
        q = st2Var6;
        r = new st2[]{st2Var, st2Var2, st2Var3, st2Var4, st2Var5, st2Var6};
    }

    public static st2 valueOf(String str) {
        return (st2) Enum.valueOf(st2.class, str);
    }

    public static st2[] values() {
        return (st2[]) r.clone();
    }
}
