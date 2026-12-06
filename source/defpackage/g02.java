package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g02 {
    public final h02 a;
    public final String b;
    public final List c;

    public g02(h02 h02Var, String str, List list) {
        this.a = h02Var;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g02)) {
            return false;
        }
        g02 g02Var = (g02) obj;
        return this.a == g02Var.a && this.b.equals(g02Var.b) && this.c.equals(g02Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + gn4.d(this.a.hashCode() * 31, 29791, this.b);
    }

    public final String toString() {
        return "ExternalPlaylistResult(source=" + this.a + ", title=" + this.b + ", author=null, artworkUrl=null, rows=" + this.c + ")";
    }
}
