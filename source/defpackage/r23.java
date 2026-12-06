package defpackage;

import com.auditive.app.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 r23[], still in use, count: 1, list:
  (r0v1 r23[]) from 0x003c: CONSTRUCTOR (r0v1 r23[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:61) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class r23 {
    LIBRARY(R.string.ytimp_tab_library),
    SEARCH(R.string.ytimp_tab_search),
    LINK(R.string.ytimp_tab_link),
    CSV(R.string.ytimp_tab_csv);

    public static final /* synthetic */ jv1 r;
    public final int i;

    static {
        r = new jv1(r23VarArr);
    }

    public r23(int i) {
        super(str, i);
        this.i = i;
    }

    public static r23 valueOf(String str) {
        return (r23) Enum.valueOf(r23.class, str);
    }

    public static r23[] values() {
        return (r23[]) q.clone();
    }
}
