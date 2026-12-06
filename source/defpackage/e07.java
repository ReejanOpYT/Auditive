package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e07[], still in use, count: 1, list:
  (r0v1 e07[]) from 0x0019: CONSTRUCTOR (r0v1 e07[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:26) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class e07 {
    /* JADX INFO: Fake field, exist only in values array */
    WARNING(1),
    /* JADX INFO: Fake field, exist only in values array */
    FATAL(2);

    public static final i98 m = new i98((byte) 29);
    public static final e07[] n;
    public static final /* synthetic */ jv1 p = new jv1(new e07[]{new e07(1), new e07(2)});
    public final byte i;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object next;
        e07[] e07VarArr = new e07[256];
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
            } while (((e07) next).i != i);
            e07VarArr[i] = next;
        }
        n = e07VarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e07(int i) {
        super(str, i);
        this.i = i;
    }

    public static e07 valueOf(String str) {
        return (e07) Enum.valueOf(e07.class, str);
    }

    public static e07[] values() {
        return (e07[]) o.clone();
    }
}
