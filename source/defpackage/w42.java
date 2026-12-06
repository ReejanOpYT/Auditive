package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w42 {
    public final String a;
    public final String b;
    public final String c;
    public int d = -1;

    public w42(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w42)) {
            return false;
        }
        w42 w42Var = (w42) obj;
        return this.a.equals(w42Var.a) && this.b.equals(w42Var.b) && this.c.equals(w42Var.c);
    }

    public final int hashCode() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iHashCode = (this.a.hashCode() ^ this.b.hashCode()) ^ this.c.hashCode();
        this.d = iHashCode;
        return iHashCode;
    }
}
