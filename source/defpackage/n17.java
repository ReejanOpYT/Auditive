package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 n17[], still in use, count: 1, list:
  (r0v1 n17[]) from 0x0032: CONSTRUCTOR (r1v2 jv1) = (r0v1 n17[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:51) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class n17 {
    /* JADX INFO: Fake field, exist only in values array */
    SSL3(768),
    /* JADX INFO: Fake field, exist only in values array */
    TLS10(769),
    /* JADX INFO: Fake field, exist only in values array */
    TLS11(770),
    TLS12(771);

    public static final m17 m;
    public static final jv1 n;
    public final short i;

    static {
        jv1 jv1Var = new jv1(n17VarArr);
        m = new m17();
        n = jv1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n17(int i) {
        super(str, i);
        this.i = i;
    }

    public static n17 valueOf(String str) {
        return (n17) Enum.valueOf(n17.class, str);
    }

    public static n17[] values() {
        return (n17[]) p.clone();
    }
}
