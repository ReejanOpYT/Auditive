package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 bv3[], still in use, count: 1, list:
  (r0v1 bv3[]) from 0x0028: CONSTRUCTOR (r0v1 bv3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:41) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class bv3 {
    OFF("off"),
    /* JADX INFO: Fake field, exist only in values array */
    TRACK("track"),
    /* JADX INFO: Fake field, exist only in values array */
    ALBUM("album");

    public static final av3 Companion = new av3();
    public static final /* synthetic */ jv1 o;
    public final String i;

    static {
        o = new jv1(new bv3[]{r0, new bv3("track"), new bv3("album")});
    }

    public bv3(String str) {
        super(str, i);
        this.i = str;
    }

    public static bv3 valueOf(String str) {
        return (bv3) Enum.valueOf(bv3.class, str);
    }

    public static bv3[] values() {
        return (bv3[]) n.clone();
    }
}
