package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 va6[], still in use, count: 1, list:
  (r0v1 va6[]) from 0x0021: CONSTRUCTOR (r0v1 va6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:34) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class va6 {
    /* JADX INFO: Fake field, exist only in values array */
    ExplicitPrime(1),
    /* JADX INFO: Fake field, exist only in values array */
    ExplicitChar(2),
    /* JADX INFO: Fake field, exist only in values array */
    NamedCurve(3);

    public static final b98 m = new b98((byte) 27);
    public static final va6[] n;
    public static final /* synthetic */ jv1 p = new jv1(new va6[]{new va6(1), new va6(2), new va6(3)});
    public final byte i;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object next;
        va6[] va6VarArr = new va6[256];
        for (int i = 0; i < 256; i++) {
            jv1 jv1Var = p;
            jv1Var.getClass();
            f1 f1Var = new f1(jv1Var, (byte) 0);
            do {
                if (!f1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = f1Var.next();
            } while (((va6) next).i != i);
            va6VarArr[i] = next;
        }
        n = va6VarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public va6(int i) {
        super(str, i);
        this.i = i;
    }

    public static va6 valueOf(String str) {
        return (va6) Enum.valueOf(va6.class, str);
    }

    public static va6[] values() {
        return (va6[]) o.clone();
    }
}
