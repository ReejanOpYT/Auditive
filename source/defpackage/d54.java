package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class d54 implements n90 {
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final b54 z;
    public final Uri i;
    public final String m;
    public final String n;
    public final int o;
    public final int p;
    public final String q;
    public final String r;

    static {
        int i = nl7.a;
        s = Integer.toString(0, 36);
        t = Integer.toString(1, 36);
        u = Integer.toString(2, 36);
        v = Integer.toString(3, 36);
        w = Integer.toString(4, 36);
        x = Integer.toString(5, 36);
        y = Integer.toString(6, 36);
        z = new b54((byte) 0);
    }

    public d54(c54 c54Var) {
        this.i = c54Var.a;
        this.m = c54Var.b;
        this.n = c54Var.c;
        this.o = c54Var.d;
        this.p = c54Var.e;
        this.q = c54Var.f;
        this.r = c54Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d54)) {
            return false;
        }
        d54 d54Var = (d54) obj;
        return this.i.equals(d54Var.i) && nl7.a(this.m, d54Var.m) && nl7.a(this.n, d54Var.n) && this.o == d54Var.o && this.p == d54Var.p && nl7.a(this.q, d54Var.q) && nl7.a(this.r, d54Var.r);
    }

    public final int hashCode() {
        int iHashCode = this.i.hashCode() * 31;
        String str = this.m;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.n;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.o) * 31) + this.p) * 31;
        String str3 = this.q;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.r;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
