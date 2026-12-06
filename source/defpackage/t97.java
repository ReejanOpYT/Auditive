package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t97 implements n90 {
    public static final Object C = new Object();
    public static final Object D = new Object();
    public static final e54 E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public int A;
    public long B;
    public Object m;
    public Object o;
    public long p;
    public long q;
    public long r;
    public boolean s;
    public boolean t;
    public boolean u;
    public x44 v;
    public boolean w;
    public long x;
    public long y;
    public int z;
    public Object i = C;
    public e54 n = E;

    static {
        r44 r44Var = new r44();
        u44 u44Var = new u44();
        List list = Collections.EMPTY_LIST;
        j23 j23Var = m23.m;
        rt5 rt5Var = rt5.p;
        z44 z44Var = z44.n;
        Uri uri = Uri.EMPTY;
        l5.j(((Uri) u44Var.e) == null || ((UUID) u44Var.d) != null);
        y44 y44Var = null;
        v44 v44Var = null;
        if (uri != null) {
            if (((UUID) u44Var.d) != null) {
                v44Var = new v44(u44Var);
            }
            y44Var = new y44(uri, null, v44Var, null, list, null, rt5Var, null, -9223372036854775807L);
        }
        E = new e54("androidx.media3.common.Timeline", new t44(r44Var), y44Var, new x44(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), l54.T, z44Var);
        int i = nl7.a;
        F = Integer.toString(1, 36);
        G = Integer.toString(2, 36);
        H = Integer.toString(3, 36);
        I = Integer.toString(4, 36);
        J = Integer.toString(5, 36);
        K = Integer.toString(6, 36);
        L = Integer.toString(7, 36);
        M = Integer.toString(8, 36);
        N = Integer.toString(9, 36);
        O = Integer.toString(10, 36);
        P = Integer.toString(11, 36);
        Q = Integer.toString(12, 36);
        R = Integer.toString(13, 36);
    }

    public final boolean a() {
        l5.j(this.u == (this.v != null));
        return this.v != null;
    }

    public final void b(Object obj, e54 e54Var, Object obj2, long j, long j2, long j3, boolean z, boolean z2, x44 x44Var, long j4, long j5, int i, int i2, long j6) {
        y44 y44Var;
        this.i = obj;
        this.n = e54Var != null ? e54Var : E;
        this.m = (e54Var == null || (y44Var = e54Var.m) == null) ? null : y44Var.s;
        this.o = obj2;
        this.p = j;
        this.q = j2;
        this.r = j3;
        this.s = z;
        this.t = z2;
        this.u = x44Var != null;
        this.v = x44Var;
        this.x = j4;
        this.y = j5;
        this.z = i;
        this.A = i2;
        this.B = j6;
        this.w = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t97.class.equals(obj.getClass())) {
            t97 t97Var = (t97) obj;
            if (nl7.a(this.i, t97Var.i) && nl7.a(this.n, t97Var.n) && nl7.a(this.o, t97Var.o) && nl7.a(this.v, t97Var.v) && this.p == t97Var.p && this.q == t97Var.q && this.r == t97Var.r && this.s == t97Var.s && this.t == t97Var.t && this.w == t97Var.w && this.x == t97Var.x && this.y == t97Var.y && this.z == t97Var.z && this.A == t97Var.A && this.B == t97Var.B) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.n.hashCode() + ((this.i.hashCode() + 217) * 31)) * 31;
        Object obj = this.o;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        x44 x44Var = this.v;
        int iHashCode3 = (iHashCode2 + (x44Var != null ? x44Var.hashCode() : 0)) * 31;
        long j = this.p;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.q;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.r;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.s ? 1 : 0)) * 31) + (this.t ? 1 : 0)) * 31) + (this.w ? 1 : 0)) * 31;
        long j4 = this.x;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.y;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.z) * 31) + this.A) * 31;
        long j6 = this.B;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
