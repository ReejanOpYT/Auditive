package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ri1 {
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final long e;
    public final long f;

    public ri1(String str, String str2, List list, String str3, long j, long j2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = j;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri1)) {
            return false;
        }
        ri1 ri1Var = (ri1) obj;
        return ua3.m(this.a, ri1Var.a) && ua3.m(this.b, ri1Var.b) && this.c.equals(ri1Var.c) && ua3.m(this.d, ri1Var.d) && this.e == ri1Var.e && this.f == ri1Var.f;
    }

    public final int hashCode() {
        int iF = gn4.f(gn4.d(this.a.hashCode() * 31, 31, this.b), this.c, 31);
        String str = this.d;
        return Long.hashCode(this.f) + gn4.c((iF + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("DownloadedAlbum(title=", this.a, ", artist=", this.b, ", tracks=");
        sbU.append(this.c);
        sbU.append(", artworkUrl=");
        sbU.append(this.d);
        sbU.append(", totalSizeBytes=");
        sbU.append(this.e);
        sbU.append(", totalDurationMs=");
        sbU.append(this.f);
        sbU.append(")");
        return sbU.toString();
    }
}
