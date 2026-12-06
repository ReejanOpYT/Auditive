package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class el {
    public static final el i;
    public static final el m;
    public static final /* synthetic */ el[] n;

    static {
        el elVar = new el("BoundReached", 0);
        i = elVar;
        el elVar2 = new el("Finished", 1);
        m = elVar2;
        n = new el[]{elVar, elVar2};
    }

    public static el valueOf(String str) {
        return (el) Enum.valueOf(el.class, str);
    }

    public static el[] values() {
        return (el[]) n.clone();
    }
}
