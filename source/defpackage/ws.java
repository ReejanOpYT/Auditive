package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ws {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final List h;
    public final List i;
    public final List j;
    public final List k;
    public final List l;
    public final String m;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ws(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, List list3, List list4, String str8, int i) {
        String str9 = (i & 16) != 0 ? null : str5;
        String str10 = (i & 32) != 0 ? null : str6;
        String str11 = (i & 64) != 0 ? null : str7;
        int i2 = i & 512;
        pt1 pt1Var = pt1.i;
        this(str, str2, str3, str4, str9, str10, str11, pt1Var, list, i2 != 0 ? pt1Var : list2, (i & 1024) != 0 ? pt1Var : list3, (i & 2048) != 0 ? pt1Var : list4, (i & 4096) != 0 ? null : str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ws)) {
            return false;
        }
        ws wsVar = (ws) obj;
        return ua3.m(this.a, wsVar.a) && ua3.m(this.b, wsVar.b) && ua3.m(this.c, wsVar.c) && ua3.m(this.d, wsVar.d) && ua3.m(this.e, wsVar.e) && ua3.m(this.f, wsVar.f) && ua3.m(this.g, wsVar.g) && ua3.m(this.h, wsVar.h) && ua3.m(this.i, wsVar.i) && ua3.m(this.j, wsVar.j) && ua3.m(this.k, wsVar.k) && ua3.m(this.l, wsVar.l) && ua3.m(this.m, wsVar.m);
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iF = gn4.f(gn4.f(gn4.f(gn4.f(gn4.f((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, this.h, 31), this.i, 31), this.j, 31), this.k, 31), this.l, 31);
        String str6 = this.m;
        return iF + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("ArtistPageData(name=", this.a, ", browseId=", this.b, ", artworkUrl=");
        g21.x(sbU, this.c, ", bannerUrl=", this.d, ", monthlyListeners=");
        g21.x(sbU, this.e, ", subscribers=", this.f, ", bio=");
        sbU.append(this.g);
        sbU.append(", tags=");
        sbU.append(this.h);
        sbU.append(", topSongs=");
        sbU.append(this.i);
        sbU.append(", albums=");
        sbU.append(this.j);
        sbU.append(", singles=");
        sbU.append(this.k);
        sbU.append(", similarArtists=");
        sbU.append(this.l);
        sbU.append(", fallbackArtworkUrl=");
        return oj5.o(sbU, this.m, ")");
    }

    public ws(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, List list3, List list4, List list5, String str8) {
        str.getClass();
        str2.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = list;
        this.i = list2;
        this.j = list3;
        this.k = list4;
        this.l = list5;
        this.m = str8;
    }
}
