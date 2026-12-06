package defpackage;

import com.auditive.app.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 lt2[], still in use, count: 1, list:
  (r0v1 lt2[]) from 0x011b: CONSTRUCTOR (r0v1 lt2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:284) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class lt2 {
    o(R.string.home_section_hero_sub, "HERO", "hero"),
    p(R.string.home_section_quick_tiles_sub, "QUICK_TILES", "quick_tiles"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2(R.string.home_section_taste_strip_sub, "TASTE_STRIP", "taste_strip"),
    q(R.string.home_section_quick_picks_sub, "QUICK_PICKS", "quick_picks"),
    r(R.string.home_section_because_sub, "BECAUSE_YOU_LISTEN_TO", "because_you_listen_to"),
    s(R.string.home_section_fresh_sub, "FRESH_FINDS", "fresh_finds"),
    t(R.string.home_section_jump_sub, "JUMP_BACK_IN", "jump_back_in"),
    u(R.string.home_section_mixes_sub, "MIXES", "mixed_for_you"),
    v(R.string.home_section_spotlight_sub, "SPOTLIGHT", "spotlight_hero"),
    w(R.string.home_section_artists_sub, "TOP_ARTISTS", "top_artists"),
    x(R.string.home_section_heavy_sub, "HEAVY_ROTATION", "heavy_rotation"),
    y(R.string.home_section_albums_sub, "ALBUMS", "albums_in_rotation"),
    z(R.string.home_section_charts_sub, "CHARTS", "trending_charts"),
    A(R.string.home_section_releases_sub, "NEW_RELEASES", "new_releases"),
    B(R.string.home_section_friends_sub, "FRIENDS", "friends_activity");

    public static final kt2 Companion = new kt2();
    public static final /* synthetic */ jv1 D;
    public final String i;
    public final int m;
    public final int n;

    static {
        D = new jv1(new lt2[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14});
    }

    public lt2(int i, String str, String str2) {
        super(str, i);
        this.i = str2;
        this.m = i;
        this.n = i;
    }

    public static lt2 valueOf(String str) {
        return (lt2) Enum.valueOf(lt2.class, str);
    }

    public static lt2[] values() {
        return (lt2[]) C.clone();
    }
}
