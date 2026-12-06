package defpackage;

import java.util.ArrayList;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 b86[], still in use, count: 1, list:
  (r0v1 b86[]) from 0x0033: CONSTRUCTOR (r1v2 jv1) = (r0v1 b86[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:52) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class b86 {
    READ(1),
    WRITE(4),
    /* JADX INFO: Fake field, exist only in values array */
    ACCEPT(16),
    CONNECT(8);

    public static final j98 m;
    public static final b86[] n;
    public static final int[] o;
    public static final /* synthetic */ jv1 t;
    public final byte i;

    static {
        jv1 jv1Var = new jv1(b86VarArr);
        t = jv1Var;
        m = new j98((byte) 26);
        n = (b86[]) ua3.u0(jv1Var, new b86[0]);
        ArrayList arrayList = new ArrayList(pn0.S(jv1Var, 10));
        f1 f1Var = new f1(jv1Var, (byte) 0);
        while (f1Var.hasNext()) {
            arrayList.add(Integer.valueOf(((b86) f1Var.next()).i));
        }
        o = on0.R0(arrayList);
        t.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b86(int i) {
        super(str, i);
        this.i = i;
    }

    public static b86 valueOf(String str) {
        return (b86) Enum.valueOf(b86.class, str);
    }

    public static b86[] values() {
        return (b86[]) s.clone();
    }
}
