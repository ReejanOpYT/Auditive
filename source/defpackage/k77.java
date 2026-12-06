package defpackage;

import com.metrolist.innertubex.sabr.UmpReader;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k77 {
    public static final k77 d = new k77(0, 0, null, null, 0, 0, 0, 16777215);
    public final as6 a;
    public final w25 b;
    public final g85 c;

    public k77(long j, long j2, ac2 ac2Var, ya2 ya2Var, long j3, int i, long j4, int i2) {
        this(new as6((i2 & 1) != 0 ? vn0.g : j, (i2 & 2) != 0 ? o77.c : j2, (i2 & 4) != 0 ? null : ac2Var, (ub2) null, (vb2) null, (i2 & 32) != 0 ? null : ya2Var, (String) null, (i2 & Token.CASE) != 0 ? o77.c : j3, (e30) null, (e67) null, (ms3) null, vn0.g, (k47) null, (bj6) null, (b85) null), new w25((32768 & i2) != 0 ? 0 : i, 0, (i2 & 131072) != 0 ? o77.c : j4, null, null, null, 0, 0, null), null);
    }

    public static k77 a(k77 k77Var, long j, long j2, ac2 ac2Var, ya2 ya2Var, long j3, bj6 bj6Var, long j4, yn3 yn3Var, int i) {
        d67 oo0Var;
        g85 g85Var = dr7.t0;
        long jMo22getColor0d7_KjU = (i & 1) != 0 ? k77Var.a.a.mo22getColor0d7_KjU() : j;
        long j5 = (i & 2) != 0 ? k77Var.a.b : j2;
        ac2 ac2Var2 = (i & 4) != 0 ? k77Var.a.c : ac2Var;
        as6 as6Var = k77Var.a;
        ub2 ub2Var = as6Var.d;
        vb2 vb2Var = as6Var.e;
        ya2 ya2Var2 = (i & 32) != 0 ? as6Var.f : ya2Var;
        String str = (i & 64) != 0 ? as6Var.g : "tnum";
        long j6 = (i & Token.CASE) != 0 ? as6Var.h : j3;
        e30 e30Var = as6Var.i;
        e67 e67Var = as6Var.j;
        ms3 ms3Var = as6Var.k;
        long j7 = as6Var.l;
        k47 k47Var = (i & 4096) != 0 ? as6Var.m : k47.c;
        bj6 bj6Var2 = (i & SharedConstants.DefaultBufferSize) != 0 ? as6Var.n : bj6Var;
        fp1 fp1Var = as6Var.p;
        w25 w25Var = k77Var.b;
        int i2 = w25Var.a;
        int i3 = (i & 65536) != 0 ? w25Var.b : 1;
        long j8 = (i & 131072) != 0 ? w25Var.c : j4;
        f67 f67Var = w25Var.d;
        g85 g85Var2 = (i & 524288) != 0 ? k77Var.c : g85Var;
        yn3 yn3Var2 = (i & 1048576) != 0 ? w25Var.f : yn3Var;
        int i4 = w25Var.g;
        int i5 = i3;
        int i6 = w25Var.h;
        z67 z67Var = (i & UmpReader.DEFAULT_MAX_PART_SIZE) != 0 ? w25Var.i : z67.d;
        long jMo22getColor0d7_KjU2 = as6Var.a.mo22getColor0d7_KjU();
        int i7 = vn0.h;
        if (hi7.a(jMo22getColor0d7_KjU, jMo22getColor0d7_KjU2)) {
            oo0Var = as6Var.a;
        } else {
            oo0Var = jMo22getColor0d7_KjU != 16 ? new oo0(jMo22getColor0d7_KjU) : c67.a;
        }
        return new k77(new as6(oo0Var, j5, ac2Var2, ub2Var, vb2Var, ya2Var2, str, j6, e30Var, e67Var, ms3Var, j7, k47Var, bj6Var2, g85Var2 != null ? g85Var2.a : null, fp1Var), new w25(i2, i5, j8, f67Var, g85Var2 != null ? g85Var2.b : null, yn3Var2, i4, i6, z67Var), g85Var2);
    }

    public static k77 e(k77 k77Var, long j, long j2, ac2 ac2Var, ya2 ya2Var, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? o77.c : j2;
        ac2 ac2Var2 = (i2 & 4) != 0 ? null : ac2Var;
        ya2 ya2Var2 = (i2 & 32) != 0 ? null : ya2Var;
        long j6 = (i2 & Token.CASE) != 0 ? o77.c : j3;
        long j7 = vn0.g;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & 131072) != 0 ? o77.c : j4;
        as6 as6VarA = bs6.a(k77Var.a, j, null, Float.NaN, j5, ac2Var2, null, null, ya2Var2, null, j6, null, null, null, j7, null, null, null, null);
        w25 w25VarA = x25.a(k77Var.b, i3, 0, j8, null, null, null, 0, 0, null);
        return (k77Var.a == as6VarA && k77Var.b == w25VarA) ? k77Var : new k77(as6VarA, w25VarA);
    }

    public final long b() {
        return this.a.a.mo22getColor0d7_KjU();
    }

    public final boolean c(k77 k77Var) {
        if (this != k77Var) {
            return ua3.m(this.b, k77Var.b) && this.a.a(k77Var.a);
        }
        return true;
    }

    public final k77 d(k77 k77Var) {
        return (k77Var == null || k77Var.equals(d)) ? this : new k77(this.a.c(k77Var.a), this.b.a(k77Var.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k77)) {
            return false;
        }
        k77 k77Var = (k77) obj;
        return ua3.m(this.a, k77Var.a) && ua3.m(this.b, k77Var.b) && ua3.m(this.c, k77Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        g85 g85Var = this.c;
        return iHashCode + (g85Var != null ? g85Var.hashCode() : 0);
    }

    public final String toString() {
        String strI = vn0.i(b());
        as6 as6Var = this.a;
        p80 p80VarA = as6Var.a.a();
        float fB = as6Var.a.b();
        String strD = o77.d(as6Var.b);
        ac2 ac2Var = as6Var.c;
        ub2 ub2Var = as6Var.d;
        vb2 vb2Var = as6Var.e;
        ya2 ya2Var = as6Var.f;
        String str = as6Var.g;
        String strD2 = o77.d(as6Var.h);
        e30 e30Var = as6Var.i;
        e67 e67Var = as6Var.j;
        ms3 ms3Var = as6Var.k;
        String strI2 = vn0.i(as6Var.l);
        k47 k47Var = as6Var.m;
        bj6 bj6Var = as6Var.n;
        fp1 fp1Var = as6Var.p;
        w25 w25Var = this.b;
        String strA = h37.a(w25Var.a);
        String strA2 = m47.a(w25Var.b);
        String strD3 = o77.d(w25Var.c);
        f67 f67Var = w25Var.d;
        yn3 yn3Var = w25Var.f;
        String strA3 = sn3.a(w25Var.g);
        String strA4 = c03.a(w25Var.h);
        z67 z67Var = w25Var.i;
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append(strI);
        sb.append(", brush=");
        sb.append(p80VarA);
        sb.append(", alpha=");
        sb.append(fB);
        sb.append(", fontSize=");
        sb.append(strD);
        sb.append(", fontWeight=");
        sb.append(ac2Var);
        sb.append(", fontStyle=");
        sb.append(ub2Var);
        sb.append(", fontSynthesis=");
        sb.append(vb2Var);
        sb.append(", fontFamily=");
        sb.append(ya2Var);
        sb.append(", fontFeatureSettings=");
        g21.x(sb, str, ", letterSpacing=", strD2, ", baselineShift=");
        sb.append(e30Var);
        sb.append(", textGeometricTransform=");
        sb.append(e67Var);
        sb.append(", localeList=");
        sb.append(ms3Var);
        sb.append(", background=");
        sb.append(strI2);
        sb.append(", textDecoration=");
        sb.append(k47Var);
        sb.append(", shadow=");
        sb.append(bj6Var);
        sb.append(", drawStyle=");
        sb.append(fp1Var);
        sb.append(", textAlign=");
        sb.append(strA);
        sb.append(", textDirection=");
        g21.x(sb, strA2, ", lineHeight=", strD3, ", textIndent=");
        sb.append(f67Var);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(yn3Var);
        sb.append(", lineBreak=");
        sb.append(strA3);
        sb.append(", hyphens=");
        sb.append(strA4);
        sb.append(", textMotion=");
        sb.append(z67Var);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k77(as6 as6Var, w25 w25Var) {
        b85 b85Var = as6Var.o;
        s75 s75Var = w25Var.e;
        this(as6Var, w25Var, (b85Var == null && s75Var == null) ? null : new g85(b85Var, s75Var));
    }

    public k77(as6 as6Var, w25 w25Var, g85 g85Var) {
        this.a = as6Var;
        this.b = w25Var;
        this.c = g85Var;
    }
}
