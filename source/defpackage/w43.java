package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w43 {
    public final String a;
    public final String b;
    public final String c;

    public w43(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w43)) {
            return false;
        }
        w43 w43Var = (w43) obj;
        return this.a.equals(w43Var.a) && this.b.equals(w43Var.b) && this.c.equals(w43Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + gn4.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return oj5.o(g21.u("WebConfig(apiKey=", this.a, ", clientVersion=", this.b, ", visitorData="), this.c, ")");
    }
}
