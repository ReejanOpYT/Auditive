package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ut2 {
    public final String a;
    public final String b;
    public final String c;
    public final Long d;
    public final int e;
    public final boolean f;

    public ut2(String str, String str2, String str3, Long l, int i, int i2) {
        boolean z = (i2 & 32) == 0;
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = l;
        this.e = i;
        this.f = z;
    }

    public final String a() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.a.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = this.b.toLowerCase(locale);
        lowerCase2.getClass();
        return lowerCase + "|" + lowerCase2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut2)) {
            return false;
        }
        ut2 ut2Var = (ut2) obj;
        return ua3.m(this.a, ut2Var.a) && ua3.m(this.b, ut2Var.b) && ua3.m(this.c, ut2Var.c) && ua3.m(this.d, ut2Var.d) && this.e == ut2Var.e && this.f == ut2Var.f;
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        return gn4.e(g21.c(this.e, (iHashCode + (l != null ? l.hashCode() : 0)) * 31, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("HomeTrack(name=", this.a, ", artist=", this.b, ", artworkUrl=");
        sbU.append(this.c);
        sbU.append(", timestampMillis=");
        sbU.append(this.d);
        sbU.append(", playCount=");
        sbU.append(this.e);
        sbU.append(", isNowPlaying=");
        sbU.append(this.f);
        sbU.append(", videoId=null)");
        return sbU.toString();
    }
}
