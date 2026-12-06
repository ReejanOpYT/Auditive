package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class se0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final qf0 g;

    public se0(String str, String str2, String str3, String str4, String str5, String str6, qf0 qf0Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = qf0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof se0)) {
            return false;
        }
        se0 se0Var = (se0) obj;
        return ua3.m(this.a, se0Var.a) && ua3.m(this.b, se0Var.b) && ua3.m(this.c, se0Var.c) && ua3.m(this.d, se0Var.d) && ua3.m(this.e, se0Var.e) && ua3.m(this.f, se0Var.f) && this.g == se0Var.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        return this.g.hashCode() + ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("CanvasArtwork(url=", this.a, ", fallbackUrl=", this.b, ", tallUrl=");
        g21.x(sbU, this.c, ", title=", this.d, ", artist=");
        g21.x(sbU, this.e, ", album=", this.f, ", source=");
        sbU.append(this.g);
        sbU.append(")");
        return sbU.toString();
    }

    public /* synthetic */ se0(String str, String str2, String str3, String str4, qf0 qf0Var) {
        this(str, null, null, str2, str3, str4, qf0Var);
    }
}
