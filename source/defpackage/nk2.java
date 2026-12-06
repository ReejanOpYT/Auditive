package defpackage;

import java.util.Locale;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nk2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final Long f;
    public final Double g;
    public final String h;

    public /* synthetic */ nk2(String str, String str2, String str3, String str4, String str5, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str4, null, null, null, (i & Token.CASE) != 0 ? null : str5);
    }

    public static nk2 a(nk2 nk2Var, String str, String str2, String str3, String str4, String str5, int i) {
        if ((i & 1) != 0) {
            str = nk2Var.a;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = nk2Var.b;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = nk2Var.c;
        }
        String str8 = str3;
        Long l = nk2Var.e;
        Long l2 = nk2Var.f;
        Double d = nk2Var.g;
        if ((i & Token.CASE) != 0) {
            str5 = nk2Var.h;
        }
        str6.getClass();
        str7.getClass();
        return new nk2(str6, str7, str8, str4, l, l2, d, str5);
    }

    public final String b() {
        String lowerCase = g21.o(qk2.d(this.a), "|", qk2.d(this.b)).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk2)) {
            return false;
        }
        nk2 nk2Var = (nk2) obj;
        return ua3.m(this.a, nk2Var.a) && ua3.m(this.b, nk2Var.b) && ua3.m(this.c, nk2Var.c) && ua3.m(this.d, nk2Var.d) && ua3.m(this.e, nk2Var.e) && ua3.m(this.f, nk2Var.f) && ua3.m(this.g, nk2Var.g) && ua3.m(this.h, nk2Var.h);
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iD2 = gn4.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        Long l = this.e;
        int iHashCode = (iD2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Double d = this.g;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.h;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("GeneratedTrack(name=", this.a, ", artist=", this.b, ", artworkUrl=");
        g21.x(sbU, this.c, ", url=", this.d, ", listeners=");
        sbU.append(this.e);
        sbU.append(", playcount=");
        sbU.append(this.f);
        sbU.append(", match=");
        sbU.append(this.g);
        sbU.append(", album=");
        sbU.append(this.h);
        sbU.append(")");
        return sbU.toString();
    }

    public nk2(String str, String str2, String str3, String str4, Long l, Long l2, Double d, String str5) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
        this.f = l2;
        this.g = d;
        this.h = str5;
    }
}
