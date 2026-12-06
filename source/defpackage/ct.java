package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ct[], still in use, count: 1, list:
  (r0v1 ct[]) from 0x002e: CONSTRUCTOR (r0v1 ct[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:47) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ct {
    n("name_az", "Name (A-Z)"),
    /* JADX INFO: Fake field, exist only in values array */
    EF23("most_songs", "Most Songs"),
    /* JADX INFO: Fake field, exist only in values array */
    EF35("storage_size", "Storage Size");

    public static final bt Companion = new bt();
    public static final /* synthetic */ jv1 p;
    public final String i;
    public final String m;

    static {
        p = new jv1(new ct[]{r0, new ct("most_songs", "Most Songs"), new ct("storage_size", "Storage Size")});
    }

    public ct(String str, String str2) {
        super(str, i);
        this.i = str;
        this.m = str2;
    }

    public static ct valueOf(String str) {
        return (ct) Enum.valueOf(ct.class, str);
    }

    public static ct[] values() {
        return (ct[]) o.clone();
    }
}
