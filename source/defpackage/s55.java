package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s55 {
    public static final s55 i;
    public static final s55 m;
    public static final /* synthetic */ s55[] n;

    static {
        s55 s55Var = new s55("FULL_BACKUP", 0);
        i = s55Var;
        s55 s55Var2 = new s55("PLAYLIST_MIRROR", 1);
        m = s55Var2;
        n = new s55[]{s55Var, s55Var2};
    }

    public static s55 valueOf(String str) {
        return (s55) Enum.valueOf(s55.class, str);
    }

    public static s55[] values() {
        return (s55[]) n.clone();
    }
}
