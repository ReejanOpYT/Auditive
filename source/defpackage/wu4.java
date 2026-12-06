package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wu4 {
    public static final wu4 b;
    public static final wu4 c;
    public static final wu4 d;
    public static final wu4 e;
    public static final wu4 f;
    public static final wu4 g;
    public final String a;

    static {
        new wu4("2.5.4.10");
        new wu4("2.5.4.11");
        new wu4("2.5.4.6");
        new wu4("2.5.4.3");
        new wu4("2.5.29.17");
        new wu4("2.5.29.19");
        new wu4("2.5.29.15");
        new wu4("2.5.29.37");
        new wu4("1.3.6.1.5.5.7.3.1");
        new wu4("1.3.6.1.5.5.7.3.2");
        new wu4("1 2 840 113549 1 1 1");
        new wu4("1.2.840.10045.2.1");
        b = new wu4("1.2.840.10045.4.3.3");
        c = new wu4("1.2.840.10045.4.3.2");
        d = new wu4("1.2.840.113549.1.1.13");
        e = new wu4("1.2.840.113549.1.1.12");
        f = new wu4("1.2.840.113549.1.1.11");
        g = new wu4("1.2.840.113549.1.1.5");
        new wu4("1.2.840.10045.3.1.7");
    }

    public wu4(String str) {
        this.a = str;
        List listU0 = wv6.u0(str, new String[]{".", Stream.ID_UNKNOWN}, 6);
        ArrayList arrayList = new ArrayList(pn0.S(listU0, 10));
        Iterator it = listU0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt(wv6.I0((String) it.next()).toString())));
        }
        on0.R0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wu4) && this.a.equals(((wu4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OID(identifier=" + this.a + ')';
    }
}
