package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y44 implements n90 {
    public static final String A;
    public static final String B;
    public static final gc2 C;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public final Uri i;
    public final String m;
    public final v44 n;
    public final q44 o;
    public final List p;
    public final String q;
    public final m23 r;
    public final Object s;
    public final long t;

    static {
        int i = nl7.a;
        u = Integer.toString(0, 36);
        v = Integer.toString(1, 36);
        w = Integer.toString(2, 36);
        x = Integer.toString(3, 36);
        y = Integer.toString(4, 36);
        z = Integer.toString(5, 36);
        A = Integer.toString(6, 36);
        B = Integer.toString(7, 36);
        C = new gc2((byte) 28);
    }

    public y44(Uri uri, String str, v44 v44Var, q44 q44Var, List list, String str2, m23 m23Var, Object obj, long j) {
        this.i = uri;
        this.m = str;
        this.n = v44Var;
        this.o = q44Var;
        this.p = list;
        this.q = str2;
        this.r = m23Var;
        j23 j23Var = m23.m;
        b70.g(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        while (i < m23Var.size()) {
            d54 d54Var = (d54) m23Var.get(i);
            c54 c54Var = new c54();
            c54Var.a = d54Var.i;
            c54Var.b = d54Var.m;
            c54Var.c = d54Var.n;
            c54Var.d = d54Var.o;
            c54Var.e = d54Var.p;
            c54Var.f = d54Var.q;
            c54Var.g = d54Var.r;
            a54 a54Var = new a54(c54Var);
            int i3 = i2 + 1;
            if (objArrCopyOf.length < i3) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, f23.e(objArrCopyOf.length, i3));
            } else {
                if (z2) {
                    objArrCopyOf = (Object[]) objArrCopyOf.clone();
                }
                objArrCopyOf[i2] = a54Var;
                i++;
                i2++;
            }
            z2 = false;
            objArrCopyOf[i2] = a54Var;
            i++;
            i2++;
        }
        m23.j(i2, objArrCopyOf);
        this.s = obj;
        this.t = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y44)) {
            return false;
        }
        y44 y44Var = (y44) obj;
        return this.i.equals(y44Var.i) && nl7.a(this.m, y44Var.m) && nl7.a(this.n, y44Var.n) && nl7.a(this.o, y44Var.o) && this.p.equals(y44Var.p) && nl7.a(this.q, y44Var.q) && this.r.equals(y44Var.r) && nl7.a(this.s, y44Var.s) && Long.valueOf(this.t).equals(Long.valueOf(y44Var.t));
    }

    public final int hashCode() {
        int iHashCode = this.i.hashCode() * 31;
        String str = this.m;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        v44 v44Var = this.n;
        int iHashCode3 = (iHashCode2 + (v44Var == null ? 0 : v44Var.hashCode())) * 31;
        q44 q44Var = this.o;
        int iHashCode4 = (this.p.hashCode() + ((iHashCode3 + (q44Var == null ? 0 : q44Var.hashCode())) * 31)) * 31;
        String str2 = this.q;
        int iHashCode5 = (this.r.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Object obj = this.s;
        return (int) ((((long) (iHashCode5 + (obj != null ? obj.hashCode() : 0))) * 31) + this.t);
    }
}
