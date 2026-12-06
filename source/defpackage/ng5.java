package defpackage;

import com.auditive.app.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ng5[], still in use, count: 1, list:
  (r0v1 ng5[]) from 0x0043: CONSTRUCTOR (r0v1 ng5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:68) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ng5 {
    CUSTOM(R.string.pd_sort_custom),
    /* JADX INFO: Fake field, exist only in values array */
    DATE_ADDED(R.string.pd_sort_date),
    /* JADX INFO: Fake field, exist only in values array */
    NAME(R.string.pd_sort_name),
    /* JADX INFO: Fake field, exist only in values array */
    ARTIST(R.string.pd_sort_artist),
    PLAY_TIME(R.string.pd_sort_playtime);

    public static final /* synthetic */ jv1 p;
    public final int i;

    static {
        p = new jv1(ng5VarArr);
    }

    public ng5(int i) {
        super(str, i);
        this.i = i;
    }

    public static ng5 valueOf(String str) {
        return (ng5) Enum.valueOf(ng5.class, str);
    }

    public static ng5[] values() {
        return (ng5[]) o.clone();
    }
}
