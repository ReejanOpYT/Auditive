package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yl {
    public static final yl i;
    public static final yl m;
    public static final yl n;
    public static final yl o;
    public static final yl p;
    public static final yl q;
    public static final yl r;
    public static final /* synthetic */ yl[] s;

    static {
        yl ylVar = new yl("Paragraph", 0);
        i = ylVar;
        yl ylVar2 = new yl("Span", 1);
        m = ylVar2;
        yl ylVar3 = new yl("VerbatimTts", 2);
        n = ylVar3;
        yl ylVar4 = new yl("Url", 3);
        o = ylVar4;
        yl ylVar5 = new yl("Link", 4);
        p = ylVar5;
        yl ylVar6 = new yl("Clickable", 5);
        q = ylVar6;
        yl ylVar7 = new yl("String", 6);
        r = ylVar7;
        s = new yl[]{ylVar, ylVar2, ylVar3, ylVar4, ylVar5, ylVar6, ylVar7};
    }

    public static yl valueOf(String str) {
        return (yl) Enum.valueOf(yl.class, str);
    }

    public static yl[] values() {
        return (yl[]) s.clone();
    }
}
