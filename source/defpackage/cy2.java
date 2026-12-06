package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cy2 {
    public static final cy2 d = new cy2("HTTP", 3, 0);
    public static final cy2 e = new cy2("HTTP", 2, 0);
    public static final cy2 f = new cy2("HTTP", 1, 1);
    public static final cy2 g = new cy2("HTTP", 1, 0);
    public final String a;
    public final int b;
    public final int c;

    public cy2(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cy2)) {
            return false;
        }
        cy2 cy2Var = (cy2) obj;
        return this.a.equals(cy2Var.a) && this.b == cy2Var.b && this.c == cy2Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + g21.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.a + '/' + this.b + '.' + this.c;
    }
}
