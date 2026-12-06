package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h66 {
    public static final h66 i;
    public static final h66 m;
    public static final h66 n;
    public static final h66 o;
    public static final h66 p;
    public static final /* synthetic */ h66[] q;

    static {
        h66 h66Var = new h66("TRACKS", 0);
        i = h66Var;
        h66 h66Var2 = new h66("ARTISTS", 1);
        m = h66Var2;
        h66 h66Var3 = new h66("ALBUMS", 2);
        n = h66Var3;
        h66 h66Var4 = new h66("PLAYLISTS", 3);
        o = h66Var4;
        h66 h66Var5 = new h66("USERS", 4);
        p = h66Var5;
        q = new h66[]{h66Var, h66Var2, h66Var3, h66Var4, h66Var5};
    }

    public static h66 valueOf(String str) {
        return (h66) Enum.valueOf(h66.class, str);
    }

    public static h66[] values() {
        return (h66[]) q.clone();
    }
}
