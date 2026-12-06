package defpackage;

import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCRecentKiosk;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 h9[], still in use, count: 1, list:
  (r0v1 h9[]) from 0x003a: CONSTRUCTOR (r0v1 h9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:59) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h9 {
    n("title_az", "Title (A-Z)"),
    /* JADX INFO: Fake field, exist only in values array */
    EF23("artist_az", "Artist (A-Z)"),
    /* JADX INFO: Fake field, exist only in values array */
    EF35("most_tracks", "Most Tracks"),
    /* JADX INFO: Fake field, exist only in values array */
    EF47(MediaCCCRecentKiosk.KIOSK_ID, "Recently Added");

    public static final g9 Companion = new g9();
    public static final /* synthetic */ jv1 p;
    public final String i;
    public final String m;

    static {
        p = new jv1(new h9[]{r0, new h9("artist_az", "Artist (A-Z)"), new h9("most_tracks", "Most Tracks"), new h9(MediaCCCRecentKiosk.KIOSK_ID, "Recently Added")});
    }

    public h9(String str, String str2) {
        super(str, i);
        this.i = str;
        this.m = str2;
    }

    public static h9 valueOf(String str) {
        return (h9) Enum.valueOf(h9.class, str);
    }

    public static h9[] values() {
        return (h9[]) o.clone();
    }
}
