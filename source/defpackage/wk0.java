package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wk0 {
    public final short a;
    public final String b;
    public final String c;
    public final v66 d;
    public final String e;
    public final short f;
    public final byte g;
    public final byte h;
    public final byte i;
    public final String j;
    public final short k;
    public final gp2 l;
    public final wl6 m;
    public final xk0 n;
    public final int o;
    public final int p;

    /* JADX WARN: Multi-variable type inference failed */
    public wk0(short s, String str, String str2, v66 v66Var, String str3, int i, int i2, int i3, int i4, String str4, int i5, gp2 gp2Var, wl6 wl6Var, xk0 xk0Var) {
        this.a = s;
        this.b = str;
        this.c = str2;
        this.d = v66Var;
        this.e = str3;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = str4;
        this.k = i5;
        this.l = gp2Var;
        this.m = wl6Var;
        this.n = xk0Var;
        this.o = i / 8;
        this.p = i5 / 8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk0)) {
            return false;
        }
        wk0 wk0Var = (wk0) obj;
        return this.a == wk0Var.a && ua3.m(this.b, wk0Var.b) && ua3.m(this.c, wk0Var.c) && this.d == wk0Var.d && ua3.m(this.e, wk0Var.e) && this.f == wk0Var.f && this.g == wk0Var.g && this.h == wk0Var.h && this.i == wk0Var.i && ua3.m(this.j, wk0Var.j) && this.k == wk0Var.k && this.l == wk0Var.l && this.m == wk0Var.m && this.n == wk0Var.n;
    }

    public final int hashCode() {
        return this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + g21.c(this.k, gn4.d(g21.c(this.i, g21.c(this.h, g21.c(this.g, g21.c(this.f, gn4.d((this.d.hashCode() + gn4.d(gn4.d(Short.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31, this.e), 31), 31), 31), 31), 31, this.j), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CipherSuite(code=" + ((int) this.a) + ", name=" + this.b + ", openSSLName=" + this.c + ", exchangeType=" + this.d + ", jdkCipherName=" + this.e + ", keyStrength=" + ((int) this.f) + ", fixedIvLength=" + ((int) this.g) + ", ivLength=" + ((int) this.h) + ", cipherTagSizeInBytes=" + ((int) this.i) + ", macName=" + this.j + ", macStrength=" + ((int) this.k) + ", hash=" + this.l + ", signatureAlgorithm=" + this.m + ", cipherType=" + this.n + ')';
    }

    public /* synthetic */ wk0(short s, String str, String str2, v66 v66Var, int i, gp2 gp2Var, wl6 wl6Var) {
        this(s, str, str2, v66Var, "AES/GCM/NoPadding", i, 4, 12, 16, "AEAD", 0, gp2Var, wl6Var, xk0.i);
    }
}
