package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cp6 {
    public final String a;
    public final String b;
    public final boolean c;
    public final xo6 d;

    public cp6(String str, String str2, boolean z, xo6 xo6Var) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = xo6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cp6.class != obj.getClass()) {
            return false;
        }
        cp6 cp6Var = (cp6) obj;
        return ua3.m(this.a, cp6Var.a) && ua3.m(this.b, cp6Var.b) && this.c == cp6Var.c && this.d == cp6Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + gn4.e((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.c);
    }
}
