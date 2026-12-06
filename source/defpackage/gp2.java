package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gp2[], still in use, count: 1, list:
  (r0v1 gp2[]) from 0x0079: CONSTRUCTOR (r0v1 gp2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:122) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gp2 {
    /* JADX INFO: Fake field, exist only in values array */
    NONE((byte) 0, VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN),
    /* JADX INFO: Fake field, exist only in values array */
    MD5((byte) 1, "MD5", "HmacMD5"),
    SHA1((byte) 2, "SHA-1", "HmacSHA1"),
    /* JADX INFO: Fake field, exist only in values array */
    SHA224((byte) 3, "SHA-224", "HmacSHA224"),
    SHA256((byte) 4, "SHA-256", "HmacSHA256"),
    SHA384((byte) 5, "SHA-384", "HmacSHA384"),
    SHA512((byte) 6, "SHA-512", "HmacSHA512"),
    /* JADX INFO: Fake field, exist only in values array */
    INTRINSIC((byte) 8, "INTRINSIC", "Intrinsic");

    public static final g98 o = new g98(16);
    public static final /* synthetic */ jv1 u;
    public final byte i;
    public final String m;
    public final String n;

    static {
        u = new jv1(new gp2[]{r0, r1, r2, r3, r4, r5, r6, new gp2((byte) 8, "INTRINSIC", "Intrinsic")});
    }

    public gp2(byte b, String str, String str2) {
        super(str, i);
        this.i = b;
        this.m = str;
        this.n = str2;
    }

    public static gp2 valueOf(String str) {
        return (gp2) Enum.valueOf(gp2.class, str);
    }

    public static gp2[] values() {
        return (gp2[]) t.clone();
    }
}
