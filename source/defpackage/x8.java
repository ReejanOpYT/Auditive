package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x8 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final List j;
    public final List k;
    public final List l;

    public x8(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, List list2, List list3) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        list2.getClass();
        list3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = list;
        this.k = list2;
        this.l = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8)) {
            return false;
        }
        x8 x8Var = (x8) obj;
        return ua3.m(this.a, x8Var.a) && ua3.m(this.b, x8Var.b) && ua3.m(this.c, x8Var.c) && ua3.m(this.d, x8Var.d) && ua3.m(this.e, x8Var.e) && ua3.m(this.f, x8Var.f) && ua3.m(this.g, x8Var.g) && ua3.m(this.h, x8Var.h) && ua3.m(this.i, x8Var.i) && ua3.m(this.j, x8Var.j) && ua3.m(this.k, x8Var.k) && ua3.m(this.l, x8Var.l);
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iD2 = gn4.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iHashCode = (iD2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        return this.l.hashCode() + gn4.f(gn4.f((iHashCode4 + (str6 != null ? str6.hashCode() : 0)) * 31, this.j, 31), this.k, 31);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("AlbumPageData(title=", this.a, ", artist=", this.b, ", artistBrowseId=");
        g21.x(sbU, this.c, ", browseId=", this.d, ", artworkUrl=");
        g21.x(sbU, this.e, ", releaseYear=", this.f, ", trackCountText=");
        g21.x(sbU, this.g, ", durationText=", this.h, ", description=");
        sbU.append(this.i);
        sbU.append(", genres=");
        sbU.append(this.j);
        sbU.append(", tracks=");
        sbU.append(this.k);
        sbU.append(", otherAlbums=");
        sbU.append(this.l);
        sbU.append(")");
        return sbU.toString();
    }

    public /* synthetic */ x8(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, List list2) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, pt1.i, list, list2);
    }
}
