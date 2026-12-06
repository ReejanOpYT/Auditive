package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pe {
    public static final pe i;
    public static final pe m;
    public static final /* synthetic */ pe[] n;

    static {
        pe peVar = new pe("SHOW_ORIGINAL", 0);
        i = peVar;
        pe peVar2 = new pe("SHOW_TRANSLATED", 1);
        m = peVar2;
        n = new pe[]{peVar, peVar2};
    }

    public static pe valueOf(String str) {
        return (pe) Enum.valueOf(pe.class, str);
    }

    public static pe[] values() {
        return (pe[]) n.clone();
    }
}
