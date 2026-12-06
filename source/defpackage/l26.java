package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l26 {
    public static final l26 i;
    public static final l26 m;
    public static final l26 n;
    public static final l26 o;
    public static final l26 p;
    public static final /* synthetic */ l26[] q;

    static {
        l26 l26Var = new l26("TopBar", 0);
        i = l26Var;
        l26 l26Var2 = new l26("MainContent", 1);
        m = l26Var2;
        l26 l26Var3 = new l26("Snackbar", 2);
        n = l26Var3;
        l26 l26Var4 = new l26("Fab", 3);
        o = l26Var4;
        l26 l26Var5 = new l26("BottomBar", 4);
        p = l26Var5;
        q = new l26[]{l26Var, l26Var2, l26Var3, l26Var4, l26Var5};
    }

    public static l26 valueOf(String str) {
        return (l26) Enum.valueOf(l26.class, str);
    }

    public static l26[] values() {
        return (l26[]) q.clone();
    }
}
