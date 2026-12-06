package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wf0 {
    public static final wf0 i;
    public static final wf0 m;
    public static final /* synthetic */ wf0[] n;

    static {
        wf0 wf0Var = new wf0("Song", 0);
        i = wf0Var;
        wf0 wf0Var2 = new wf0("Lyrics", 1);
        m = wf0Var2;
        n = new wf0[]{wf0Var, wf0Var2};
    }

    public static wf0 valueOf(String str) {
        return (wf0) Enum.valueOf(wf0.class, str);
    }

    public static wf0[] values() {
        return (wf0[]) n.clone();
    }
}
