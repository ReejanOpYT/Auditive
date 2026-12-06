package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kw7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;

    public kw7(String str, String str2, String str3, String str4, String str5, Integer num) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw7)) {
            return false;
        }
        kw7 kw7Var = (kw7) obj;
        return ua3.m(this.a, kw7Var.a) && ua3.m(this.b, kw7Var.b) && ua3.m(this.c, kw7Var.c) && ua3.m(this.d, kw7Var.d) && ua3.m(this.e, kw7Var.e) && ua3.m(this.f, kw7Var.f);
    }

    public final int hashCode() {
        int iD = gn4.d(gn4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("YouTubeMusicTrack(videoId=", this.a, ", title=", this.b, ", artist=");
        g21.x(sbU, this.c, ", album=", this.d, ", artworkUrl=");
        sbU.append(this.e);
        sbU.append(", durationSeconds=");
        sbU.append(this.f);
        sbU.append(")");
        return sbU.toString();
    }

    public /* synthetic */ kw7(String str, String str2, String str3, String str4, String str5, Integer num, int i) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : num);
    }
}
