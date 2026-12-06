package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bs1 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public int c;
    public int d;
    public int e;
    public Object f;

    public bs1(ul ulVar, long j) {
        String str = ulVar.m;
        xo xoVar = new xo((byte) 1);
        xoVar.d = str;
        xoVar.b = -1;
        xoVar.c = -1;
        this.f = xoVar;
        this.b = b77.f(j);
        this.c = b77.e(j);
        this.d = -1;
        this.e = -1;
        int iF = b77.f(j);
        int iE = b77.e(j);
        if (iF < 0 || iF > str.length()) {
            ed0.k(oj5.k("start (", iF, ") offset is outside of text region ", str.length()));
            throw null;
        }
        if (iE < 0 || iE > str.length()) {
            ed0.k(oj5.k("end (", iE, ") offset is outside of text region ", str.length()));
            throw null;
        }
        if (iF <= iE) {
            return;
        }
        ed0.j(oj5.k("Do not set reversed range: ", iF, " > ", iE));
        throw null;
    }

    public void a(int i, int i2) {
        long jC = jk6.c(i, i2);
        ((xo) this.f).q(i, i2, VideoStream.RESOLUTION_UNKNOWN);
        long jI = vc1.I(jk6.c(this.b, this.c), jC);
        h(b77.f(jI));
        g(b77.e(jI));
        int i3 = this.d;
        if (i3 != -1) {
            long jI2 = vc1.I(jk6.c(i3, this.e), jC);
            if (b77.c(jI2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = b77.f(jI2);
                this.e = b77.e(jI2);
            }
        }
    }

    public char b(int i) {
        xo xoVar = (xo) this.f;
        zk0 zk0Var = (zk0) xoVar.e;
        if (zk0Var == null) {
            return ((String) xoVar.d).charAt(i);
        }
        if (i < xoVar.b) {
            return ((String) xoVar.d).charAt(i);
        }
        int iC = zk0Var.b - zk0Var.c();
        int i2 = xoVar.b;
        if (i >= iC + i2) {
            return ((String) xoVar.d).charAt(i - ((iC - xoVar.c) + i2));
        }
        int i3 = i - i2;
        int i4 = zk0Var.c;
        char[] cArr = (char[]) zk0Var.e;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + zk0Var.d];
    }

    public b77 c() {
        int i = this.d;
        if (i != -1) {
            return new b77(jk6.c(i, this.e));
        }
        return null;
    }

    public void d(int i, int i2, String str) {
        xo xoVar = (xo) this.f;
        if (i < 0 || i > xoVar.e()) {
            ed0.k(oj5.k("start (", i, ") offset is outside of text region ", xoVar.e()));
            return;
        }
        if (i2 < 0 || i2 > xoVar.e()) {
            ed0.k(oj5.k("end (", i2, ") offset is outside of text region ", xoVar.e()));
            return;
        }
        if (i > i2) {
            ed0.j(oj5.k("Do not set reversed range: ", i, " > ", i2));
            return;
        }
        xoVar.q(i, i2, str);
        h(str.length() + i);
        g(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public void e(int i, int i2) {
        xo xoVar = (xo) this.f;
        if (i < 0 || i > xoVar.e()) {
            ed0.k(oj5.k("start (", i, ") offset is outside of text region ", xoVar.e()));
            return;
        }
        if (i2 < 0 || i2 > xoVar.e()) {
            ed0.k(oj5.k("end (", i2, ") offset is outside of text region ", xoVar.e()));
        } else if (i >= i2) {
            ed0.j(oj5.k("Do not set reversed or empty range: ", i, " > ", i2));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public void f(int i, int i2) {
        xo xoVar = (xo) this.f;
        if (i < 0 || i > xoVar.e()) {
            ed0.k(oj5.k("start (", i, ") offset is outside of text region ", xoVar.e()));
            return;
        }
        if (i2 < 0 || i2 > xoVar.e()) {
            ed0.k(oj5.k("end (", i2, ") offset is outside of text region ", xoVar.e()));
        } else if (i > i2) {
            ed0.j(oj5.k("Do not set reversed range: ", i, " > ", i2));
        } else {
            h(i);
            g(i2);
        }
    }

    public void g(int i) {
        if (!(i >= 0)) {
            d43.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public void h(int i) {
        if (!(i >= 0)) {
            d43.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return ((xo) this.f).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ bs1() {
    }

    public bs1(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = bArr;
    }
}
