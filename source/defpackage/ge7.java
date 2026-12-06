package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ge7 implements n90 {
    public final int A;
    public final int B;
    public final m23 C;
    public final ee7 D;
    public final m23 E;
    public final int F;
    public final int G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public final wt5 K;
    public final p23 L;
    public final int i;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final boolean v;
    public final m23 w;
    public final int x;
    public final m23 y;
    public final int z;

    static {
        new ge7(new fe7());
        int i = nl7.a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
    }

    public ge7(fe7 fe7Var) {
        this.i = fe7Var.a;
        this.m = fe7Var.b;
        this.n = fe7Var.c;
        this.o = fe7Var.d;
        this.p = fe7Var.e;
        this.q = fe7Var.f;
        this.r = fe7Var.g;
        this.s = fe7Var.h;
        this.t = fe7Var.i;
        this.u = fe7Var.j;
        this.v = fe7Var.k;
        this.w = fe7Var.l;
        this.x = fe7Var.m;
        this.y = fe7Var.n;
        this.z = fe7Var.o;
        this.A = fe7Var.p;
        this.B = fe7Var.q;
        this.C = fe7Var.r;
        this.D = fe7Var.s;
        this.E = fe7Var.t;
        this.F = fe7Var.u;
        this.G = fe7Var.v;
        this.H = fe7Var.w;
        this.I = fe7Var.x;
        this.J = fe7Var.y;
        this.K = wt5.a(fe7Var.z);
        this.L = p23.l(fe7Var.A);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ge7 ge7Var = (ge7) obj;
        if (this.i == ge7Var.i && this.m == ge7Var.m && this.n == ge7Var.n && this.o == ge7Var.o && this.p == ge7Var.p && this.q == ge7Var.q && this.r == ge7Var.r && this.s == ge7Var.s && this.v == ge7Var.v && this.t == ge7Var.t && this.u == ge7Var.u && this.w.equals(ge7Var.w) && this.x == ge7Var.x && this.y.equals(ge7Var.y) && this.z == ge7Var.z && this.A == ge7Var.A && this.B == ge7Var.B && this.C.equals(ge7Var.C) && this.D.equals(ge7Var.D) && this.E.equals(ge7Var.E) && this.F == ge7Var.F && this.G == ge7Var.G && this.H == ge7Var.H && this.I == ge7Var.I && this.J == ge7Var.J) {
            return ec1.W(ge7Var.K, this.K) && this.L.equals(ge7Var.L);
        }
        return false;
    }

    public int hashCode() {
        return this.L.hashCode() + ((this.K.hashCode() + ((((((((((((this.E.hashCode() + ((this.D.hashCode() + ((this.C.hashCode() + ((((((((this.y.hashCode() + ((((this.w.hashCode() + ((((((((((((((((((((((this.i + 31) * 31) + this.m) * 31) + this.n) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31) + this.r) * 31) + this.s) * 31) + (this.v ? 1 : 0)) * 31) + this.t) * 31) + this.u) * 31)) * 31) + this.x) * 31)) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31)) * 31)) * 31)) * 31) + this.F) * 31) + this.G) * 31) + (this.H ? 1 : 0)) * 31) + (this.I ? 1 : 0)) * 31) + (this.J ? 1 : 0)) * 31)) * 31);
    }
}
