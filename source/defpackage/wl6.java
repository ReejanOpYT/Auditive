package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wl6[], still in use, count: 1, list:
  (r0v1 wl6[]) from 0x003f: CONSTRUCTOR (r0v1 wl6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:64) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wl6 {
    /* JADX INFO: Fake field, exist only in values array */
    ANON((byte) 0),
    RSA((byte) 1),
    /* JADX INFO: Fake field, exist only in values array */
    DSA((byte) 2),
    ECDSA((byte) 3),
    /* JADX INFO: Fake field, exist only in values array */
    ED25519((byte) 7),
    /* JADX INFO: Fake field, exist only in values array */
    ED448((byte) 8);

    public static final g98 m = new g98(27);
    public static final /* synthetic */ jv1 q;
    public final byte i;

    static {
        q = new jv1(new wl6[]{r0, r1, r2, r3, new wl6((byte) 7), new wl6((byte) 8)});
    }

    public wl6(byte b) {
        super(str, i);
        this.i = b;
    }

    public static wl6 valueOf(String str) {
        return (wl6) Enum.valueOf(wl6.class, str);
    }

    public static wl6[] values() {
        return (wl6[]) p.clone();
    }
}
