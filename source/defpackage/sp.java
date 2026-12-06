package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 sp[], still in use, count: 1, list:
  (r0v3 sp[]) from 0x00a6: CONSTRUCTOR (r1v2 jv1) = (r0v3 sp[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:167) call: jv1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class sp {
    SYSTEM("system"),
    /* JADX INFO: Fake field, exist only in values array */
    ENGLISH("en"),
    /* JADX INFO: Fake field, exist only in values array */
    TURKISH("tr"),
    CHINESE_SIMPLIFIED("zh-CN"),
    /* JADX INFO: Fake field, exist only in values array */
    RUSSIAN("ru"),
    PORTUGUESE_BRAZIL("pt-BR"),
    /* JADX INFO: Fake field, exist only in values array */
    SPANISH("es"),
    INDONESIAN("id"),
    /* JADX INFO: Fake field, exist only in values array */
    HINDI("hi"),
    /* JADX INFO: Fake field, exist only in values array */
    GERMAN("de"),
    /* JADX INFO: Fake field, exist only in values array */
    FRENCH("fr"),
    /* JADX INFO: Fake field, exist only in values array */
    JAPANESE("ja"),
    /* JADX INFO: Fake field, exist only in values array */
    KOREAN("ko"),
    /* JADX INFO: Fake field, exist only in values array */
    ARABIC("ar");

    public static final rp Companion;
    public static final List m;
    public static final /* synthetic */ jv1 s;
    public final String i;

    static {
        jv1 jv1Var = new jv1(spVarArr);
        s = jv1Var;
        Companion = new rp();
        m = on0.S0(jv1Var);
    }

    public sp(String str) {
        super(str, i);
        this.i = str;
    }

    public static sp valueOf(String str) {
        return (sp) Enum.valueOf(sp.class, str);
    }

    public static sp[] values() {
        return (sp[]) r.clone();
    }
}
