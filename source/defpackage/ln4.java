package defpackage;

import org.mozilla.javascript.Token;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v14 ln4[], still in use, count: 1, list:
  (r0v14 ln4[]) from 0x013b: CONSTRUCTOR (r0v14 ln4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:316) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ln4 {
    /* JADX INFO: Fake field, exist only in values array */
    secp224k1((short) 1, Token.TO_OBJECT),
    /* JADX INFO: Fake field, exist only in values array */
    secp224r1((short) 2, Token.TO_OBJECT),
    /* JADX INFO: Fake field, exist only in values array */
    sect163r2((short) 3, Token.TO_OBJECT),
    /* JADX INFO: Fake field, exist only in values array */
    sect193r1((short) 4, 193),
    /* JADX INFO: Fake field, exist only in values array */
    secp256k1((short) 5, 193),
    /* JADX INFO: Fake field, exist only in values array */
    sect233k1((short) 6, 233),
    /* JADX INFO: Fake field, exist only in values array */
    sect233r1((short) 7, 233),
    /* JADX INFO: Fake field, exist only in values array */
    sect239k1((short) 8, 239),
    /* JADX INFO: Fake field, exist only in values array */
    sect283k1((short) 9, 283),
    /* JADX INFO: Fake field, exist only in values array */
    sect283r1((short) 10, 283),
    /* JADX INFO: Fake field, exist only in values array */
    sect409k1((short) 11, 409),
    /* JADX INFO: Fake field, exist only in values array */
    sect409r1((short) 12, 409),
    /* JADX INFO: Fake field, exist only in values array */
    sect571k1((short) 13, 571),
    /* JADX INFO: Fake field, exist only in values array */
    sect571r1((short) 14, 571),
    /* JADX INFO: Fake field, exist only in values array */
    secp160k1((short) 15, 160),
    /* JADX INFO: Fake field, exist only in values array */
    secp256k1((short) 16, 160),
    /* JADX INFO: Fake field, exist only in values array */
    secp224k1((short) 17, 160),
    /* JADX INFO: Fake field, exist only in values array */
    secp224r1((short) 18, 192),
    /* JADX INFO: Fake field, exist only in values array */
    secp256k1((short) 19, 192),
    /* JADX INFO: Fake field, exist only in values array */
    secp224k1((short) 20, 224),
    /* JADX INFO: Fake field, exist only in values array */
    secp224r1((short) 21, 224),
    /* JADX INFO: Fake field, exist only in values array */
    secp256k1((short) 22, 256),
    secp256r1((short) 23, 256),
    secp384r1((short) 24, 384),
    /* JADX INFO: Fake field, exist only in values array */
    secp521r1((short) 25, 521);

    public static final i98 n = new i98((byte) 21);
    public static final /* synthetic */ jv1 r;
    public final byte i;
    public final short m;

    static {
        r = new jv1(new ln4[]{r1, r2, r3, r4, r0, r6, r5, r8, r9, r7, r11, r10, r13, r12, r15, r0, r1, r2, r0, r1, r2, r0, r1, r2, new ln4((short) 25, 521)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ln4(short s, int i) {
        super(str, i);
        this.i = s;
        this.m = i;
    }

    public static ln4 valueOf(String str) {
        return (ln4) Enum.valueOf(ln4.class, str);
    }

    public static ln4[] values() {
        return (ln4[]) q.clone();
    }
}
