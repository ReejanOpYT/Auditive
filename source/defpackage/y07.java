package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 y07[], still in use, count: 1, list:
  (r0v1 y07[]) from 0x0057: CONSTRUCTOR (r0v1 y07[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:88) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class y07 {
    /* JADX INFO: Fake field, exist only in values array */
    SERVER_NAME(0),
    /* JADX INFO: Fake field, exist only in values array */
    MAX_FRAGMENT_LENGTH(1),
    /* JADX INFO: Fake field, exist only in values array */
    CLIENT_CERTIFICATE_URL(2),
    /* JADX INFO: Fake field, exist only in values array */
    TRUSTED_CA_KEYS(3),
    /* JADX INFO: Fake field, exist only in values array */
    TRUNCATED_HMAC(4),
    /* JADX INFO: Fake field, exist only in values array */
    STATUS_REQUEST(5),
    /* JADX INFO: Fake field, exist only in values array */
    ELLIPTIC_CURVES(10),
    /* JADX INFO: Fake field, exist only in values array */
    EC_POINT_FORMAT(11),
    /* JADX INFO: Fake field, exist only in values array */
    SIGNATURE_ALGORITHMS(13);

    public static final x07 m = new x07(0);
    public static final /* synthetic */ jv1 o = new jv1(new y07[]{new y07(0), new y07(1), new y07(2), new y07(3), new y07(4), new y07(5), new y07(10), new y07(11), new y07(13)});
    public final byte i;

    static {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y07(short s) {
        super(str, i);
        this.i = s;
    }

    public static y07 valueOf(String str) {
        return (y07) Enum.valueOf(y07.class, str);
    }

    public static y07[] values() {
        return (y07[]) n.clone();
    }
}
