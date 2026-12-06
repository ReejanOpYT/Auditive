package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w25 implements ql {
    public final int a;
    public final int b;
    public final long c;
    public final f67 d;
    public final s75 e;
    public final yn3 f;
    public final int g;
    public final int h;
    public final z67 i;

    public w25(int i, int i2, long j, f67 f67Var, s75 s75Var, yn3 yn3Var, int i3, int i4, z67 z67Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = f67Var;
        this.e = s75Var;
        this.f = yn3Var;
        this.g = i3;
        this.h = i4;
        this.i = z67Var;
        p77[] p77VarArr = o77.b;
        if (o77.a(j, o77.c)) {
            return;
        }
        if (o77.c(j) >= 0.0f) {
            return;
        }
        d43.b("lineHeight can't be negative (" + o77.c(j) + ")");
    }

    public final w25 a(w25 w25Var) {
        return w25Var == null ? this : x25.a(this, w25Var.a, w25Var.b, w25Var.c, w25Var.d, w25Var.e, w25Var.f, w25Var.g, w25Var.h, w25Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w25)) {
            return false;
        }
        w25 w25Var = (w25) obj;
        return this.a == w25Var.a && this.b == w25Var.b && o77.a(this.c, w25Var.c) && ua3.m(this.d, w25Var.d) && ua3.m(this.e, w25Var.e) && ua3.m(this.f, w25Var.f) && this.g == w25Var.g && this.h == w25Var.h && ua3.m(this.i, w25Var.i);
    }

    public final int hashCode() {
        int iC = g21.c(this.b, Integer.hashCode(this.a) * 31, 31);
        p77[] p77VarArr = o77.b;
        int iC2 = gn4.c(iC, 31, this.c);
        f67 f67Var = this.d;
        int iHashCode = (iC2 + (f67Var != null ? f67Var.hashCode() : 0)) * 31;
        s75 s75Var = this.e;
        int iHashCode2 = (iHashCode + (s75Var != null ? s75Var.hashCode() : 0)) * 31;
        yn3 yn3Var = this.f;
        int iC3 = g21.c(this.h, g21.c(this.g, (iHashCode2 + (yn3Var != null ? yn3Var.hashCode() : 0)) * 31, 31), 31);
        z67 z67Var = this.i;
        return iC3 + (z67Var != null ? z67Var.hashCode() : 0);
    }

    public final String toString() {
        String strA = h37.a(this.a);
        String strA2 = m47.a(this.b);
        String strD = o77.d(this.c);
        String strA3 = sn3.a(this.g);
        String strA4 = c03.a(this.h);
        StringBuilder sbU = g21.u("ParagraphStyle(textAlign=", strA, ", textDirection=", strA2, ", lineHeight=");
        sbU.append(strD);
        sbU.append(", textIndent=");
        sbU.append(this.d);
        sbU.append(", platformStyle=");
        sbU.append(this.e);
        sbU.append(", lineHeightStyle=");
        sbU.append(this.f);
        sbU.append(", lineBreak=");
        g21.x(sbU, strA3, ", hyphens=", strA4, ", textMotion=");
        sbU.append(this.i);
        sbU.append(")");
        return sbU.toString();
    }
}
