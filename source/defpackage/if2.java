package defpackage;

import com.auditive.app.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 if2[], still in use, count: 1, list:
  (r0v1 if2[]) from 0x002d: CONSTRUCTOR (r0v1 if2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:46) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class if2 {
    RECENT(R.string.fr_tab_recent),
    TOP_TRACKS(R.string.fr_tab_tracks),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_ARTISTS(R.string.fr_tab_artists);

    public static final /* synthetic */ jv1 p;
    public final int i;

    static {
        p = new jv1(if2VarArr);
    }

    public if2(int i) {
        super(str, i);
        this.i = i;
    }

    public static if2 valueOf(String str) {
        return (if2) Enum.valueOf(if2.class, str);
    }

    public static if2[] values() {
        return (if2[]) o.clone();
    }
}
