package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wc7 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;

    public wc7(int i, int i2, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc7)) {
            return false;
        }
        wc7 wc7Var = (wc7) obj;
        return this.a.equals(wc7Var.a) && this.b.equals(wc7Var.b) && this.c == wc7Var.c && this.d == wc7Var.d && this.e.equals(wc7Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + g21.c(this.d, g21.c(this.c, gn4.d(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("ParsedDashManifest(initUrl=", this.a, ", mediaTemplate=", this.b, ", segmentCount=");
        gn4.A(sbU, this.c, ", startNumber=", this.d, ", codec=");
        return oj5.o(sbU, this.e, ")");
    }
}
