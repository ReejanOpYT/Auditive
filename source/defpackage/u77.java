package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 u77[], still in use, count: 1, list:
  (r0v1 u77[]) from 0x002c: CONSTRUCTOR (r0v1 u77[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class u77 {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    public static final t77 Companion = new t77();
    public static final /* synthetic */ jv1 q;
    public final String i;

    static {
        q = new jv1(new u77[]{r0, r1, r2});
    }

    public u77(String str) {
        super(str, i);
        this.i = str;
    }

    public static u77 valueOf(String str) {
        return (u77) Enum.valueOf(u77.class, str);
    }

    public static u77[] values() {
        return (u77[]) p.clone();
    }
}
