package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iy7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final zx7 f;
    public final String g;

    public iy7(String str, String str2, String str3, String str4, long j, zx7 zx7Var, String str5) {
        str.getClass();
        str2.getClass();
        zx7Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = zx7Var;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy7)) {
            return false;
        }
        iy7 iy7Var = (iy7) obj;
        return ua3.m(this.a, iy7Var.a) && ua3.m(this.b, iy7Var.b) && ua3.m(this.c, iy7Var.c) && ua3.m(this.d, iy7Var.d) && this.e == iy7Var.e && ua3.m(this.f, iy7Var.f) && this.g.equals(iy7Var.g);
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return this.g.hashCode() + ((this.f.hashCode() + gn4.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.e)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("PendingListen(title=", this.a, ", artist=", this.b, ", album=");
        g21.x(sbU, this.c, ", videoId=", this.d, ", durationMs=");
        sbU.append(this.e);
        sbU.append(", account=");
        sbU.append(this.f);
        return oj5.p(sbU, ", sessionId=", this.g, ")");
    }
}
