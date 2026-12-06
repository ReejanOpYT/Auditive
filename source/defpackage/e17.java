package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e17[], still in use, count: 1, list:
  (r0v1 e17[]) from 0x0038: CONSTRUCTOR (r0v1 e17[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class e17 {
    ChangeCipherSpec(20),
    Alert(21),
    Handshake(22),
    ApplicationData(23);

    public static final d17 m = new d17();
    public static final e17[] n;
    public static final /* synthetic */ jv1 t;
    public final byte i;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object next;
        byte b = 0;
        t = new jv1(new e17[]{r0, r1, r2, r4});
        e17[] e17VarArr = new e17[256];
        for (int i = 0; i < 256; i++) {
            jv1 jv1Var = t;
            jv1Var.getClass();
            f1 f1Var = new f1(jv1Var, b);
            do {
                if (!f1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = f1Var.next();
            } while (((e17) next).i != i);
            e17VarArr[i] = next;
        }
        n = e17VarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e17(int i) {
        super(str, i);
        this.i = i;
    }

    public static e17 valueOf(String str) {
        return (e17) Enum.valueOf(e17.class, str);
    }

    public static e17[] values() {
        return (e17[]) s.clone();
    }
}
