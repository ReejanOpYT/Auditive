package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 b17[], still in use, count: 1, list:
  (r0v1 b17[]) from 0x0074: CONSTRUCTOR (r0v1 b17[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:117) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class b17 {
    HelloRequest(0),
    ClientHello(1),
    ServerHello(2),
    Certificate(11),
    /* JADX INFO: Fake field, exist only in values array */
    ServerKeyExchange(12),
    /* JADX INFO: Fake field, exist only in values array */
    CertificateRequest(13),
    /* JADX INFO: Fake field, exist only in values array */
    ServerDone(14),
    /* JADX INFO: Fake field, exist only in values array */
    CertificateVerify(15),
    ClientKeyExchange(16),
    Finished(20);

    public static final a17 m = new a17();
    public static final b17[] n;
    public static final /* synthetic */ jv1 v;
    public final byte i;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object next;
        byte b = 0;
        v = new jv1(new b17[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9});
        b17[] b17VarArr = new b17[256];
        for (int i = 0; i < 256; i++) {
            jv1 jv1Var = v;
            jv1Var.getClass();
            f1 f1Var = new f1(jv1Var, b);
            do {
                if (!f1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = f1Var.next();
            } while (((b17) next).i != i);
            b17VarArr[i] = next;
        }
        n = b17VarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b17(int i) {
        super(str, i);
        this.i = i;
    }

    public static b17 valueOf(String str) {
        return (b17) Enum.valueOf(b17.class, str);
    }

    public static b17[] values() {
        return (b17[]) u.clone();
    }
}
