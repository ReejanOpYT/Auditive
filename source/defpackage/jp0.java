package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jp0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public jp0(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp0)) {
            return false;
        }
        jp0 jp0Var = (jp0) obj;
        return this.a.equals(jp0Var.a) && this.b.equals(jp0Var.b) && this.c.equals(jp0Var.c) && this.d.equals(jp0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + gn4.d(gn4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return g21.q(g21.u("Entry(song=", this.a, ", artist=", this.b, ", album="), this.c, ", url=", this.d, ")");
    }
}
