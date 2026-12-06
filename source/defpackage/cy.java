package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cy {
    public static final cy i;
    public static final cy m;
    public static final cy n;
    public static final cy o;
    public static final cy p;
    public static final /* synthetic */ cy[] q;

    static {
        cy cyVar = new cy("FLAC", 0);
        i = cyVar;
        cy cyVar2 = new cy("MP4", 1);
        m = cyVar2;
        cy cyVar3 = new cy("WEBM", 2);
        n = cyVar3;
        cy cyVar4 = new cy("OGG", 3);
        o = cyVar4;
        cy cyVar5 = new cy("OTHER", 4);
        p = cyVar5;
        q = new cy[]{cyVar, cyVar2, cyVar3, cyVar4, cyVar5};
    }

    public static cy valueOf(String str) {
        return (cy) Enum.valueOf(cy.class, str);
    }

    public static cy[] values() {
        return (cy[]) q.clone();
    }
}
