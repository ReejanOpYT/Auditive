package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s97 implements n90 {
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public Object i;
    public Object m;
    public int n;
    public long o;
    public long p;
    public boolean q;
    public m6 r = m6.q;

    static {
        int i = nl7.a;
        s = Integer.toString(0, 36);
        t = Integer.toString(1, 36);
        u = Integer.toString(2, 36);
        v = Integer.toString(3, 36);
        w = Integer.toString(4, 36);
    }

    public final long a(int i, int i2) {
        l6 l6VarA = this.r.a(i);
        if (l6VarA.m != -1) {
            return l6VarA.q[i2];
        }
        return -9223372036854775807L;
    }

    public final int b(long j) {
        l6 l6VarA;
        int i;
        m6 m6Var = this.r;
        long j2 = this.o;
        int i2 = m6Var.i;
        if (j != Long.MIN_VALUE && (j2 == -9223372036854775807L || j < j2)) {
            int i3 = m6Var.o;
            while (i3 < i2 && ((m6Var.a(i3).i != Long.MIN_VALUE && m6Var.a(i3).i <= j) || ((i = (l6VarA = m6Var.a(i3)).m) != -1 && l6VarA.a(-1) >= i))) {
                i3++;
            }
            if (i3 < i2) {
                return i3;
            }
        }
        return -1;
    }

    public final int c(long j) {
        m6 m6Var = this.r;
        long j2 = this.o;
        int i = m6Var.i - 1;
        int i2 = i - (m6Var.b(i) ? 1 : 0);
        while (i2 >= 0 && j != Long.MIN_VALUE) {
            l6 l6VarA = m6Var.a(i2);
            long j3 = l6VarA.i;
            if (j3 != Long.MIN_VALUE) {
                if (j >= j3) {
                    break;
                }
                i2--;
            } else {
                if (j2 != -9223372036854775807L && ((!l6VarA.s || l6VarA.m != -1) && j >= j2)) {
                    break;
                }
                i2--;
            }
        }
        if (i2 >= 0) {
            l6 l6VarA2 = m6Var.a(i2);
            int i3 = l6VarA2.m;
            if (i3 != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = l6VarA2.p[i4];
                    if (i5 != 0 && i5 != 1) {
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    public final long d(int i) {
        return this.r.a(i).i;
    }

    public final int e(int i, int i2) {
        l6 l6VarA = this.r.a(i);
        if (l6VarA.m != -1) {
            return l6VarA.p[i2];
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s97.class.equals(obj.getClass())) {
            s97 s97Var = (s97) obj;
            if (nl7.a(this.i, s97Var.i) && nl7.a(this.m, s97Var.m) && this.n == s97Var.n && this.o == s97Var.o && this.p == s97Var.p && this.q == s97Var.q && nl7.a(this.r, s97Var.r)) {
                return true;
            }
        }
        return false;
    }

    public final int f(int i) {
        return this.r.a(i).a(-1);
    }

    public final boolean g(int i) {
        m6 m6Var = this.r;
        return i == m6Var.i - 1 && m6Var.b(i);
    }

    public final boolean h(int i) {
        return this.r.a(i).s;
    }

    public final int hashCode() {
        Object obj = this.i;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.m;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.n) * 31;
        long j = this.o;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.p;
        return this.r.hashCode() + ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.q ? 1 : 0)) * 31);
    }

    public final void i(Object obj, Object obj2, int i, long j, long j2, m6 m6Var, boolean z) {
        this.i = obj;
        this.m = obj2;
        this.n = i;
        this.o = j;
        this.p = j2;
        this.r = m6Var;
        this.q = z;
    }
}
