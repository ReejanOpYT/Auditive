package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j16 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final long f;
    public final String g;
    public final String h;
    public final boolean i;
    public final String j;
    public final String k;
    public final Integer l;

    public /* synthetic */ j16(long j, String str, String str2, String str3, List list, long j2, String str4, String str5, boolean z, String str6, String str7, Integer num, int i) {
        this(j, str, str2, str3, list, j2, (i & 64) != 0 ? null : str4, (i & Token.CASE) != 0 ? null : str5, (i & 256) != 0 ? false : z, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : num);
    }

    public static j16 a(j16 j16Var, ArrayList arrayList, boolean z, String str, Integer num, int i) {
        long j = j16Var.a;
        String str2 = j16Var.b;
        String str3 = j16Var.c;
        String str4 = j16Var.d;
        List list = (i & 16) != 0 ? j16Var.e : arrayList;
        long j2 = j16Var.f;
        String str5 = j16Var.g;
        String str6 = j16Var.h;
        boolean z2 = (i & 256) != 0 ? j16Var.i : z;
        String str7 = j16Var.j;
        String str8 = (i & 1024) != 0 ? j16Var.k : str;
        Integer num2 = (i & 2048) != 0 ? j16Var.l : num;
        j16Var.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        String str9 = str8;
        return new j16(j, str2, str3, str4, list, j2, str5, str6, z2, str7, str9, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j16)) {
            return false;
        }
        j16 j16Var = (j16) obj;
        return this.a == j16Var.a && ua3.m(this.b, j16Var.b) && ua3.m(this.c, j16Var.c) && ua3.m(this.d, j16Var.d) && ua3.m(this.e, j16Var.e) && this.f == j16Var.f && ua3.m(this.g, j16Var.g) && ua3.m(this.h, j16Var.h) && this.i == j16Var.i && ua3.m(this.j, j16Var.j) && ua3.m(this.k, j16Var.k) && ua3.m(this.l, j16Var.l);
    }

    public final int hashCode() {
        int iC = gn4.c(gn4.f(gn4.d(gn4.d(gn4.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), this.e, 31), 31, this.f);
        String str = this.g;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iE = gn4.e((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.i);
        String str3 = this.j;
        int iHashCode2 = (iE + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.l;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedPlaylist(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        g21.x(sb, ", subtitle=", this.c, ", mode=", this.d);
        sb.append(", tracks=");
        sb.append(this.e);
        sb.append(", createdAtMillis=");
        sb.append(this.f);
        sb.append(", discoverSignature=");
        sb.append(this.g);
        sb.append(", customCoverUri=");
        sb.append(this.h);
        sb.append(", isPinned=");
        sb.append(this.i);
        g21.x(sb, ", remotePlaylistId=", this.j, ", remoteArtworkUrl=", this.k);
        sb.append(", remoteTrackCount=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }

    public j16(long j, String str, String str2, String str3, List list, long j2, String str4, String str5, boolean z, String str6, String str7, Integer num) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = list;
        this.f = j2;
        this.g = str4;
        this.h = str5;
        this.i = z;
        this.j = str6;
        this.k = str7;
        this.l = num;
    }
}
