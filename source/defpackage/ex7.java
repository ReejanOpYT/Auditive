package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ex7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public ex7(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public static ex7 a(ex7 ex7Var, String str, String str2, int i) {
        String str3 = ex7Var.a;
        String str4 = ex7Var.b;
        String str5 = ex7Var.c;
        if ((i & 8) != 0) {
            str = ex7Var.d;
        }
        String str6 = str;
        if ((i & 16) != 0) {
            str2 = ex7Var.e;
        }
        str3.getClass();
        str4.getClass();
        return new ex7(str3, str4, str5, str6, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex7)) {
            return false;
        }
        ex7 ex7Var = (ex7) obj;
        return ua3.m(this.a, ex7Var.a) && ua3.m(this.b, ex7Var.b) && ua3.m(this.c, ex7Var.c) && ua3.m(this.d, ex7Var.d) && ua3.m(this.e, ex7Var.e);
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("YouTubePlaylistSummary(id=", this.a, ", title=", this.b, ", author=");
        g21.x(sbU, this.c, ", trackCountText=", this.d, ", artworkUrl=");
        return oj5.o(sbU, this.e, ")");
    }
}
