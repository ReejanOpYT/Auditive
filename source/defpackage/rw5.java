package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rw5 implements Closeable {
    public final vn i;
    public final om5 m;
    public final String n;
    public final int o;
    public final bp2 p;
    public final up2 q;
    public final vw5 r;
    public final rw5 s;
    public final rw5 t;
    public final rw5 u;
    public final long v;
    public final long w;
    public final sc0 x;
    public uc0 y;

    public rw5(vn vnVar, om5 om5Var, String str, int i, bp2 bp2Var, up2 up2Var, vw5 vw5Var, rw5 rw5Var, rw5 rw5Var2, rw5 rw5Var3, long j, long j2, sc0 sc0Var) {
        vnVar.getClass();
        om5Var.getClass();
        str.getClass();
        this.i = vnVar;
        this.m = om5Var;
        this.n = str;
        this.o = i;
        this.p = bp2Var;
        this.q = up2Var;
        this.r = vw5Var;
        this.s = rw5Var;
        this.t = rw5Var2;
        this.u = rw5Var3;
        this.v = j;
        this.w = j2;
        this.x = sc0Var;
    }

    public static String e(rw5 rw5Var, String str) {
        rw5Var.getClass();
        String strA = rw5Var.q.a(str);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    public final uc0 c() {
        uc0 uc0Var = this.y;
        if (uc0Var != null) {
            return uc0Var;
        }
        uc0 uc0Var2 = uc0.n;
        uc0 uc0VarC0 = fu4.c0(this.q);
        this.y = uc0VarC0;
        return uc0VarC0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        vw5 vw5Var = this.r;
        if (vw5Var != null) {
            vw5Var.close();
        } else {
            ed0.l("response is not eligible for a body and must not be closed");
        }
    }

    public final boolean h() {
        int i = this.o;
        return 200 <= i && i < 300;
    }

    public final qw5 j() {
        qw5 qw5Var = new qw5();
        qw5Var.a = this.i;
        qw5Var.b = this.m;
        qw5Var.c = this.o;
        qw5Var.d = this.n;
        qw5Var.e = this.p;
        qw5Var.f = this.q.d();
        qw5Var.g = this.r;
        qw5Var.h = this.s;
        qw5Var.i = this.t;
        qw5Var.j = this.u;
        qw5Var.k = this.v;
        qw5Var.l = this.w;
        qw5Var.m = this.x;
        return qw5Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.m + ", code=" + this.o + ", message=" + this.n + ", url=" + ((zz2) this.i.b) + '}';
    }
}
