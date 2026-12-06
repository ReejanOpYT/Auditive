package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pc2 implements n90 {
    public final long A;
    public final int B;
    public final int C;
    public final float D;
    public final int E;
    public final float F;
    public final byte[] G;
    public final int H;
    public final ao0 I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public int T;
    public final String i;
    public final String m;
    public final String n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final String t;
    public final ob4 u;
    public final String v;
    public final String w;
    public final int x;
    public final List y;
    public final sp1 z;
    public static final pc2 U = new pc2(new oc2());
    public static final String V = Integer.toString(0, 36);
    public static final String W = Integer.toString(1, 36);
    public static final String X = Integer.toString(2, 36);
    public static final String Y = Integer.toString(3, 36);
    public static final String Z = Integer.toString(4, 36);
    public static final String a0 = Integer.toString(5, 36);
    public static final String b0 = Integer.toString(6, 36);
    public static final String c0 = Integer.toString(7, 36);
    public static final String d0 = Integer.toString(8, 36);
    public static final String e0 = Integer.toString(9, 36);
    public static final String f0 = Integer.toString(10, 36);
    public static final String g0 = Integer.toString(11, 36);
    public static final String h0 = Integer.toString(12, 36);
    public static final String i0 = Integer.toString(13, 36);
    public static final String j0 = Integer.toString(14, 36);
    public static final String k0 = Integer.toString(15, 36);
    public static final String l0 = Integer.toString(16, 36);
    public static final String m0 = Integer.toString(17, 36);
    public static final String n0 = Integer.toString(18, 36);
    public static final String o0 = Integer.toString(19, 36);
    public static final String p0 = Integer.toString(20, 36);
    public static final String q0 = Integer.toString(21, 36);
    public static final String r0 = Integer.toString(22, 36);
    public static final String s0 = Integer.toString(23, 36);
    public static final String t0 = Integer.toString(24, 36);
    public static final String u0 = Integer.toString(25, 36);
    public static final String v0 = Integer.toString(26, 36);
    public static final String w0 = Integer.toString(27, 36);
    public static final String x0 = Integer.toString(28, 36);
    public static final String y0 = Integer.toString(29, 36);
    public static final String z0 = Integer.toString(30, 36);
    public static final String A0 = Integer.toString(31, 36);
    public static final gc2 B0 = new gc2((byte) 1);

    public pc2(oc2 oc2Var) {
        this.i = oc2Var.a;
        this.m = oc2Var.b;
        this.n = nl7.K(oc2Var.c);
        this.o = oc2Var.d;
        this.p = oc2Var.e;
        int i = oc2Var.f;
        this.q = i;
        int i2 = oc2Var.g;
        this.r = i2;
        this.s = i2 != -1 ? i2 : i;
        this.t = oc2Var.h;
        this.u = oc2Var.i;
        this.v = oc2Var.j;
        this.w = oc2Var.k;
        this.x = oc2Var.l;
        List list = oc2Var.m;
        this.y = list == null ? Collections.EMPTY_LIST : list;
        sp1 sp1Var = oc2Var.n;
        this.z = sp1Var;
        this.A = oc2Var.o;
        this.B = oc2Var.p;
        this.C = oc2Var.q;
        this.D = oc2Var.r;
        int i3 = oc2Var.s;
        this.E = i3 == -1 ? 0 : i3;
        float f = oc2Var.t;
        this.F = f == -1.0f ? 1.0f : f;
        this.G = oc2Var.u;
        this.H = oc2Var.v;
        this.I = oc2Var.w;
        this.J = oc2Var.x;
        this.K = oc2Var.y;
        this.L = oc2Var.z;
        int i4 = oc2Var.A;
        this.M = i4 == -1 ? 0 : i4;
        int i5 = oc2Var.B;
        this.N = i5 != -1 ? i5 : 0;
        this.O = oc2Var.C;
        this.P = oc2Var.D;
        this.Q = oc2Var.E;
        this.R = oc2Var.F;
        int i6 = oc2Var.G;
        if (i6 != 0 || sp1Var == null) {
            this.S = i6;
        } else {
            this.S = 1;
        }
    }

    public final oc2 a() {
        oc2 oc2Var = new oc2();
        oc2Var.a = this.i;
        oc2Var.b = this.m;
        oc2Var.c = this.n;
        oc2Var.d = this.o;
        oc2Var.e = this.p;
        oc2Var.f = this.q;
        oc2Var.g = this.r;
        oc2Var.h = this.t;
        oc2Var.i = this.u;
        oc2Var.j = this.v;
        oc2Var.k = this.w;
        oc2Var.l = this.x;
        oc2Var.m = this.y;
        oc2Var.n = this.z;
        oc2Var.o = this.A;
        oc2Var.p = this.B;
        oc2Var.q = this.C;
        oc2Var.r = this.D;
        oc2Var.s = this.E;
        oc2Var.t = this.F;
        oc2Var.u = this.G;
        oc2Var.v = this.H;
        oc2Var.w = this.I;
        oc2Var.x = this.J;
        oc2Var.y = this.K;
        oc2Var.z = this.L;
        oc2Var.A = this.M;
        oc2Var.B = this.N;
        oc2Var.C = this.O;
        oc2Var.D = this.P;
        oc2Var.E = this.Q;
        oc2Var.F = this.R;
        oc2Var.G = this.S;
        return oc2Var;
    }

    public final boolean b(pc2 pc2Var) {
        List list = this.y;
        if (list.size() != pc2Var.y.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) pc2Var.y.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final pc2 c(pc2 pc2Var) {
        String str;
        String str2;
        int i;
        int i2;
        if (this == pc2Var) {
            return this;
        }
        int iG = zb4.g(this.w);
        String str3 = pc2Var.i;
        String str4 = pc2Var.m;
        if (str4 == null) {
            str4 = this.m;
        }
        if ((iG != 3 && iG != 1) || (str = pc2Var.n) == null) {
            str = this.n;
        }
        int i3 = this.q;
        if (i3 == -1) {
            i3 = pc2Var.q;
        }
        int i4 = this.r;
        if (i4 == -1) {
            i4 = pc2Var.r;
        }
        String str5 = this.t;
        if (str5 == null) {
            String strT = nl7.t(iG, pc2Var.t);
            if (nl7.T(strT).length == 1) {
                str5 = strT;
            }
        }
        ob4 ob4VarB = pc2Var.u;
        ob4 ob4Var = this.u;
        if (ob4Var != null) {
            ob4VarB = ob4Var.b(ob4VarB);
        }
        float f = this.D;
        if (f == -1.0f && iG == 2) {
            f = pc2Var.D;
        }
        int i5 = this.o | pc2Var.o;
        int i6 = this.p | pc2Var.p;
        sp1 sp1Var = pc2Var.z;
        ArrayList arrayList = new ArrayList();
        if (sp1Var != null) {
            str2 = sp1Var.n;
            rp1[] rp1VarArr = sp1Var.i;
            int length = rp1VarArr.length;
            int i7 = 0;
            while (i7 < length) {
                rp1[] rp1VarArr2 = rp1VarArr;
                rp1 rp1Var = rp1VarArr2[i7];
                int i8 = length;
                if (rp1Var.p != null) {
                    arrayList.add(rp1Var);
                }
                i7++;
                rp1VarArr = rp1VarArr2;
                length = i8;
            }
        } else {
            str2 = null;
        }
        sp1 sp1Var2 = this.z;
        if (sp1Var2 != null) {
            if (str2 == null) {
                str2 = sp1Var2.n;
            }
            int size = arrayList.size();
            rp1[] rp1VarArr3 = sp1Var2.i;
            int length2 = rp1VarArr3.length;
            int i9 = 0;
            while (i9 < length2) {
                int i10 = i9;
                rp1 rp1Var2 = rp1VarArr3[i10];
                rp1[] rp1VarArr4 = rp1VarArr3;
                if (rp1Var2.p != null) {
                    UUID uuid = rp1Var2.m;
                    i2 = length2;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            i = size;
                            arrayList.add(rp1Var2);
                            break;
                        }
                        i = size;
                        if (((rp1) arrayList.get(i11)).m.equals(uuid)) {
                            break;
                        }
                        i11++;
                        size = i;
                    }
                } else {
                    i = size;
                    i2 = length2;
                }
                i9 = i10 + 1;
                rp1VarArr3 = rp1VarArr4;
                length2 = i2;
                size = i;
            }
        }
        sp1 sp1Var3 = arrayList.isEmpty() ? null : new sp1(str2, arrayList);
        oc2 oc2VarA = a();
        oc2VarA.a = str3;
        oc2VarA.b = str4;
        oc2VarA.c = str;
        oc2VarA.d = i5;
        oc2VarA.e = i6;
        oc2VarA.f = i3;
        oc2VarA.g = i4;
        oc2VarA.h = str5;
        oc2VarA.i = ob4VarB;
        oc2VarA.n = sp1Var3;
        oc2VarA.r = f;
        return new pc2(oc2VarA);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && pc2.class == obj.getClass()) {
            pc2 pc2Var = (pc2) obj;
            int i2 = this.T;
            if ((i2 == 0 || (i = pc2Var.T) == 0 || i2 == i) && this.o == pc2Var.o && this.p == pc2Var.p && this.q == pc2Var.q && this.r == pc2Var.r && this.x == pc2Var.x && this.A == pc2Var.A && this.B == pc2Var.B && this.C == pc2Var.C && this.E == pc2Var.E && this.H == pc2Var.H && this.J == pc2Var.J && this.K == pc2Var.K && this.L == pc2Var.L && this.M == pc2Var.M && this.N == pc2Var.N && this.O == pc2Var.O && this.Q == pc2Var.Q && this.R == pc2Var.R && this.S == pc2Var.S && Float.compare(this.D, pc2Var.D) == 0 && Float.compare(this.F, pc2Var.F) == 0 && nl7.a(this.i, pc2Var.i) && nl7.a(this.m, pc2Var.m) && nl7.a(this.t, pc2Var.t) && nl7.a(this.v, pc2Var.v) && nl7.a(this.w, pc2Var.w) && nl7.a(this.n, pc2Var.n) && Arrays.equals(this.G, pc2Var.G) && nl7.a(this.u, pc2Var.u) && nl7.a(this.I, pc2Var.I) && nl7.a(this.z, pc2Var.z) && b(pc2Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.T;
        if (i != 0) {
            return i;
        }
        String str = this.i;
        int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.m;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.n;
        int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31) + this.r) * 31;
        String str4 = this.t;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ob4 ob4Var = this.u;
        int iHashCode5 = (iHashCode4 + (ob4Var == null ? 0 : ob4Var.hashCode())) * 31;
        String str5 = this.v;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.w;
        int iFloatToIntBits = ((((((((((((((((((((Float.floatToIntBits(this.F) + ((((Float.floatToIntBits(this.D) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.x) * 31) + ((int) this.A)) * 31) + this.B) * 31) + this.C) * 31)) * 31) + this.E) * 31)) * 31) + this.H) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.Q) * 31) + this.R) * 31) + this.S;
        this.T = iFloatToIntBits;
        return iFloatToIntBits;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.i);
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        sb.append(this.v);
        sb.append(", ");
        sb.append(this.w);
        sb.append(", ");
        sb.append(this.t);
        sb.append(", ");
        sb.append(this.s);
        sb.append(", ");
        sb.append(this.n);
        sb.append(", [");
        sb.append(this.B);
        sb.append(", ");
        sb.append(this.C);
        sb.append(", ");
        sb.append(this.D);
        sb.append(", ");
        sb.append(this.I);
        sb.append("], [");
        sb.append(this.J);
        sb.append(", ");
        return gn4.n(this.K, "])", sb);
    }
}
