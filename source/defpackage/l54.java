package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l54 implements n90 {
    public static final String A0;
    public static final b54 B0;
    public static final l54 T = new l54(new j54());
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public static final String w0;
    public static final String x0;
    public static final String y0;
    public static final String z0;
    public final Boolean A;
    public final Boolean B;
    public final Integer C;
    public final Integer D;
    public final Integer E;
    public final Integer F;
    public final Integer G;
    public final Integer H;
    public final Integer I;
    public final CharSequence J;
    public final CharSequence K;
    public final CharSequence L;
    public final Integer M;
    public final Integer N;
    public final CharSequence O;
    public final CharSequence P;
    public final CharSequence Q;
    public final Integer R;
    public final Bundle S;
    public final CharSequence i;
    public final CharSequence m;
    public final CharSequence n;
    public final CharSequence o;
    public final CharSequence p;
    public final CharSequence q;
    public final CharSequence r;
    public final yo5 s;
    public final yo5 t;
    public final byte[] u;
    public final Integer v;
    public final Uri w;
    public final Integer x;
    public final Integer y;
    public final Integer z;

    static {
        int i = nl7.a;
        U = Integer.toString(0, 36);
        V = Integer.toString(1, 36);
        W = Integer.toString(2, 36);
        X = Integer.toString(3, 36);
        Y = Integer.toString(4, 36);
        Z = Integer.toString(5, 36);
        a0 = Integer.toString(6, 36);
        b0 = Integer.toString(8, 36);
        c0 = Integer.toString(9, 36);
        d0 = Integer.toString(10, 36);
        e0 = Integer.toString(11, 36);
        f0 = Integer.toString(12, 36);
        g0 = Integer.toString(13, 36);
        h0 = Integer.toString(14, 36);
        i0 = Integer.toString(15, 36);
        j0 = Integer.toString(16, 36);
        k0 = Integer.toString(17, 36);
        l0 = Integer.toString(18, 36);
        m0 = Integer.toString(19, 36);
        n0 = Integer.toString(20, 36);
        o0 = Integer.toString(21, 36);
        p0 = Integer.toString(22, 36);
        q0 = Integer.toString(23, 36);
        r0 = Integer.toString(24, 36);
        s0 = Integer.toString(25, 36);
        t0 = Integer.toString(26, 36);
        u0 = Integer.toString(27, 36);
        v0 = Integer.toString(28, 36);
        w0 = Integer.toString(29, 36);
        x0 = Integer.toString(30, 36);
        y0 = Integer.toString(31, 36);
        z0 = Integer.toString(32, 36);
        A0 = Integer.toString(1000, 36);
        B0 = new b54((byte) 1);
    }

    public l54(j54 j54Var) {
        Boolean boolValueOf = j54Var.p;
        Integer numValueOf = j54Var.o;
        Integer numValueOf2 = j54Var.F;
        int i = 1;
        int i2 = 0;
        int i3 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case Token.GETPROP /* 33 */:
                        case Token.GETPROPNOWARN /* 34 */:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case 24:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    i3 = i;
                }
                numValueOf = Integer.valueOf(i3);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.i = j54Var.a;
        this.m = j54Var.b;
        this.n = j54Var.c;
        this.o = j54Var.d;
        this.p = j54Var.e;
        this.q = j54Var.f;
        this.r = j54Var.g;
        this.s = j54Var.h;
        this.t = j54Var.i;
        this.u = j54Var.j;
        this.v = j54Var.k;
        this.w = j54Var.l;
        this.x = j54Var.m;
        this.y = j54Var.n;
        this.z = numValueOf;
        this.A = boolValueOf;
        this.B = j54Var.q;
        Integer num = j54Var.r;
        this.C = num;
        this.D = num;
        this.E = j54Var.s;
        this.F = j54Var.t;
        this.G = j54Var.u;
        this.H = j54Var.v;
        this.I = j54Var.w;
        this.J = j54Var.x;
        this.K = j54Var.y;
        this.L = j54Var.z;
        this.M = j54Var.A;
        this.N = j54Var.B;
        this.O = j54Var.C;
        this.P = j54Var.D;
        this.Q = j54Var.E;
        this.R = numValueOf2;
        this.S = j54Var.G;
    }

    public final j54 a() {
        j54 j54Var = new j54();
        j54Var.a = this.i;
        j54Var.b = this.m;
        j54Var.c = this.n;
        j54Var.d = this.o;
        j54Var.e = this.p;
        j54Var.f = this.q;
        j54Var.g = this.r;
        j54Var.h = this.s;
        j54Var.i = this.t;
        j54Var.j = this.u;
        j54Var.k = this.v;
        j54Var.l = this.w;
        j54Var.m = this.x;
        j54Var.n = this.y;
        j54Var.o = this.z;
        j54Var.p = this.A;
        j54Var.q = this.B;
        j54Var.r = this.D;
        j54Var.s = this.E;
        j54Var.t = this.F;
        j54Var.u = this.G;
        j54Var.v = this.H;
        j54Var.w = this.I;
        j54Var.x = this.J;
        j54Var.y = this.K;
        j54Var.z = this.L;
        j54Var.A = this.M;
        j54Var.B = this.N;
        j54Var.C = this.O;
        j54Var.D = this.P;
        j54Var.E = this.Q;
        j54Var.F = this.R;
        j54Var.G = this.S;
        return j54Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l54.class == obj.getClass()) {
            l54 l54Var = (l54) obj;
            if (nl7.a(this.i, l54Var.i) && nl7.a(this.m, l54Var.m) && nl7.a(this.n, l54Var.n) && nl7.a(this.o, l54Var.o) && nl7.a(this.p, l54Var.p) && nl7.a(this.q, l54Var.q) && nl7.a(this.r, l54Var.r) && nl7.a(this.s, l54Var.s) && nl7.a(this.t, l54Var.t) && Arrays.equals(this.u, l54Var.u) && nl7.a(this.v, l54Var.v) && nl7.a(this.w, l54Var.w) && nl7.a(this.x, l54Var.x) && nl7.a(this.y, l54Var.y) && nl7.a(this.z, l54Var.z) && nl7.a(this.A, l54Var.A) && nl7.a(this.B, l54Var.B) && nl7.a(this.D, l54Var.D) && nl7.a(this.E, l54Var.E) && nl7.a(this.F, l54Var.F) && nl7.a(this.G, l54Var.G) && nl7.a(this.H, l54Var.H) && nl7.a(this.I, l54Var.I) && nl7.a(this.J, l54Var.J) && nl7.a(this.K, l54Var.K) && nl7.a(this.L, l54Var.L) && nl7.a(this.M, l54Var.M) && nl7.a(this.N, l54Var.N) && nl7.a(this.O, l54Var.O) && nl7.a(this.P, l54Var.P) && nl7.a(this.Q, l54Var.Q) && nl7.a(this.R, l54Var.R)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.i, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, Integer.valueOf(Arrays.hashCode(this.u)), this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R});
    }
}
