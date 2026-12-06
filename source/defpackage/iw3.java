package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 iw3[], still in use, count: 1, list:
  (r0v1 iw3[]) from 0x0136: CONSTRUCTOR (r0v1 iw3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:311) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class iw3 {
    o("auto", "Auto", "Fastest word-sync wins, LRCLIB fallback"),
    p("auditive", "Auditive", "Syllable & line-synced Apple lyrics first"),
    q("lrc_red", "lrc.red", "ISRC-indexed syllable TTML & LRC first"),
    r("apple_music", "Apple Music", "Syllable-synced Apple Music lyrics first"),
    s("better_lyrics", "BetterLyrics", "Word-synced lyrics first"),
    t("better_lyrics_portato", "QQ Karaoke", "QQ Music karaoke word timings first"),
    u("kugou", "Kugou", "KRC word-synced lyrics first"),
    v("bini_lyrics", "Syllable-Sync", "Recording-matched syllable lyrics first"),
    w("simp_music", "Video-Match", "Matched on the playing video first"),
    x("musixmatch", "Catalog", "Largest catalogue line-sync first"),
    y("lrclib", "LRCLIB", "Line-synced community lyrics first"),
    z("lyrics_plus", "LyricsPlus", "Syllable-synced on community mirrors first"),
    A("unison", "Unison", "Community-submitted synced lyrics first"),
    B("youtube_captions", "YouTube Captions", "Timed captions from the playing video first"),
    C("youtube_music", "YouTube Music", "Plain lyrics from the video's Lyrics tab first"),
    D("megalobiz", "Megalobiz", "Community line-synced LRC first"),
    E("genius", "Genius", "Plain-text web catalogue, tried last");

    public static final hw3 Companion = new hw3();
    public static final /* synthetic */ jv1 G;
    public final String i;
    public final String m;
    public final String n;

    static {
        G = new jv1(new iw3[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r16});
    }

    public iw3(String str, String str2, String str3) {
        super(str, i);
        this.i = str;
        this.m = str2;
        this.n = str3;
    }

    public static iw3 valueOf(String str) {
        return (iw3) Enum.valueOf(iw3.class, str);
    }

    public static iw3[] values() {
        return (iw3[]) F.clone();
    }

    public final boolean a() {
        return this == p || this == q || this == r || this == s || this == u || this == v || this == w || this == x || this == t || this == z || this == A || this == B || this == C || this == D || this == E;
    }
}
