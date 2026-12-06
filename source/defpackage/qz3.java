package defpackage;

import com.auditive.app.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qz3[], still in use, count: 1, list:
  (r0v1 qz3[]) from 0x002d: CONSTRUCTOR (r0v1 qz3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:46) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qz3 {
    FEED(R.string.nav_feed),
    /* JADX INFO: Fake field, exist only in values array */
    STATS(R.string.nav_stats),
    PLAYLISTS(R.string.nav_playlists);

    public static final /* synthetic */ jv1 p;
    public final int i;

    static {
        p = new jv1(qz3VarArr);
    }

    public qz3(int i) {
        super(str, i);
        this.i = i;
    }

    public static qz3 valueOf(String str) {
        return (qz3) Enum.valueOf(qz3.class, str);
    }

    public static qz3[] values() {
        return (qz3[]) o.clone();
    }
}
