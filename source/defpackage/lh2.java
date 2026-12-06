package defpackage;

import com.auditive.app.R;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCRecentKiosk;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 lh2[], still in use, count: 1, list:
  (r0v1 lh2[]) from 0x00a3: CONSTRUCTOR (r0v1 lh2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:164) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class lh2 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0(R.string.gen_mode_top_desc, "TOP", "top"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1(R.string.gen_mode_recent_desc, "RECENT", MediaCCCRecentKiosk.KIOSK_ID),
    o(R.string.gen_mode_song_radio_desc, "SIMILAR_TRACKS", "similar-tracks"),
    p(R.string.gen_mode_sim_artists_desc, "SIMILAR_ARTISTS", "similar-artists"),
    q(R.string.gen_mode_tag_desc, "TAG", "tag"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5(R.string.gen_mode_mix_desc, "MIX", "mix"),
    r(R.string.gen_mode_reco_desc, "RECOMMENDATIONS", "recommendations"),
    s(R.string.gen_mode_never_desc, "NEVER_HEARD", "never-heard"),
    /* JADX INFO: Fake field, exist only in values array */
    EF152(R.string.gen_mode_library_desc, "LIBRARY", "library");

    public static final /* synthetic */ jv1 u;
    public final int i;
    public final int m;
    public final String n;

    static {
        u = new jv1(lh2VarArr);
    }

    public lh2(int i, String str, String str2) {
        super(str, i);
        this.i = i;
        this.m = i;
        this.n = str2;
    }

    public static lh2 valueOf(String str) {
        return (lh2) Enum.valueOf(lh2.class, str);
    }

    public static lh2[] values() {
        return (lh2[]) t.clone();
    }
}
