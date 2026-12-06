package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vr {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public vr(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr)) {
            return false;
        }
        vr vrVar = (vr) obj;
        return ua3.m(this.a, vrVar.a) && this.b.equals(vrVar.b) && ua3.m(this.c, vrVar.c) && this.d.equals(vrVar.d) && ua3.m(this.e, vrVar.e);
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iD2 = gn4.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        return iD2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("ArtistAlbumItem(title=", this.a, ", browseId=", this.b, ", year=");
        g21.x(sbU, this.c, ", type=", this.d, ", artworkUrl=");
        return oj5.o(sbU, this.e, ")");
    }
}
