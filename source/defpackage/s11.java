package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s11 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public s11(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public static s11 a(s11 s11Var, String str, int i) {
        String str2 = s11Var.a;
        String str3 = s11Var.b;
        String str4 = (i & 4) != 0 ? s11Var.c : null;
        if ((i & 8) != 0) {
            str = s11Var.d;
        }
        str2.getClass();
        str3.getClass();
        return new s11(str2, str3, str4, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s11)) {
            return false;
        }
        s11 s11Var = (s11) obj;
        return ua3.m(this.a, s11Var.a) && ua3.m(this.b, s11Var.b) && ua3.m(this.c, s11Var.c) && ua3.m(this.d, s11Var.d);
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return g21.q(g21.u("CsvRawTrack(title=", this.a, ", artist=", this.b, ", album="), this.c, ", videoId=", this.d, ")");
    }

    public /* synthetic */ s11(int i, String str, String str2, String str3) {
        this(str, str2, (String) null, (i & 8) != 0 ? null : str3);
    }
}
