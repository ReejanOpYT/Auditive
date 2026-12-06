package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cp3 {
    public static final cp3 i;
    public static final cp3 m;
    public static final cp3 n;
    public static final cp3 o;
    public static final cp3 p;
    public static final /* synthetic */ cp3[] q;

    static {
        cp3 cp3Var = new cp3("BottomNavigation", 0);
        i = cp3Var;
        cp3 cp3Var2 = new cp3("MiniPlayer", 1);
        cp3 cp3Var3 = new cp3("PlayerControls", 2);
        m = cp3Var3;
        cp3 cp3Var4 = new cp3("FloatingControls", 3);
        n = cp3Var4;
        cp3 cp3Var5 = new cp3("ModalSheet", 4);
        o = cp3Var5;
        cp3 cp3Var6 = new cp3("ContextMenu", 5);
        cp3 cp3Var7 = new cp3("Overlay", 6);
        cp3 cp3Var8 = new cp3("Card", 7);
        p = cp3Var8;
        q = new cp3[]{cp3Var, cp3Var2, cp3Var3, cp3Var4, cp3Var5, cp3Var6, cp3Var7, cp3Var8};
    }

    public static cp3 valueOf(String str) {
        return (cp3) Enum.valueOf(cp3.class, str);
    }

    public static cp3[] values() {
        return (cp3[]) q.clone();
    }
}
