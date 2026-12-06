package defpackage;

import com.auditive.app.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 bi1[], still in use, count: 1, list:
  (r0v1 bi1[]) from 0x0088: CONSTRUCTOR (r0v1 bi1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:137) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class bi1 {
    FLAT("flat", R.string.dl_struct_flat_title, "Music/<dir>/song.flac", R.string.dl_struct_flat_short),
    /* JADX INFO: Fake field, exist only in values array */
    ARTIST_ALBUM("artist_album", R.string.dl_struct_artist_album_title, "Artist/Album/", R.string.dl_struct_artist_album_short),
    /* JADX INFO: Fake field, exist only in values array */
    ARTIST_YEAR_ALBUM("artist_year_album", R.string.dl_struct_artist_year_album_title, "Artist/[2025] Album/", R.string.dl_struct_artist_year_album_short),
    /* JADX INFO: Fake field, exist only in values array */
    ALBUM_ONLY("album_only", R.string.dl_struct_album_only_title, "Album/", R.string.dl_struct_album_only_short),
    /* JADX INFO: Fake field, exist only in values array */
    YEAR_ALBUM("year_album", R.string.dl_struct_year_album_title, "[2025] Album/", R.string.dl_struct_year_album_short),
    /* JADX INFO: Fake field, exist only in values array */
    ARTIST_ALBUM_SINGLES("artist_album_singles", R.string.dl_struct_artist_album_singles_title, "Artist/Album/ and Artist/Singles/", R.string.dl_struct_artist_album_singles_short),
    /* JADX INFO: Fake field, exist only in values array */
    ARTIST_ALBUM_SINGLES_FLAT("artist_album_singles_flat", R.string.dl_struct_artist_album_singles_flat_title, "Artist/Album/ and Artist/song.flac", R.string.dl_struct_artist_album_singles_flat_short);

    public static final ai1 Companion = new ai1();
    public static final /* synthetic */ jv1 r;
    public final String i;
    public final int m;
    public final String n;
    public final int o;

    static {
        r = new jv1(new bi1[]{r0, new bi1("artist_album", R.string.dl_struct_artist_album_title, "Artist/Album/", R.string.dl_struct_artist_album_short), new bi1("artist_year_album", R.string.dl_struct_artist_year_album_title, "Artist/[2025] Album/", R.string.dl_struct_artist_year_album_short), new bi1("album_only", R.string.dl_struct_album_only_title, "Album/", R.string.dl_struct_album_only_short), new bi1("year_album", R.string.dl_struct_year_album_title, "[2025] Album/", R.string.dl_struct_year_album_short), new bi1("artist_album_singles", R.string.dl_struct_artist_album_singles_title, "Artist/Album/ and Artist/Singles/", R.string.dl_struct_artist_album_singles_short), new bi1("artist_album_singles_flat", R.string.dl_struct_artist_album_singles_flat_title, "Artist/Album/ and Artist/song.flac", R.string.dl_struct_artist_album_singles_flat_short)});
    }

    public bi1(String str, int i, String str2, int i2) {
        super(str, i);
        this.i = str;
        this.m = i;
        this.n = str2;
        this.o = i2;
    }

    public static bi1 valueOf(String str) {
        return (bi1) Enum.valueOf(bi1.class, str);
    }

    public static bi1[] values() {
        return (bi1[]) q.clone();
    }
}
