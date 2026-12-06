package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lm0 extends vc2 {
    public final long n;
    public final long o;
    public final long p;
    public final boolean q;

    public lm0(u97 u97Var, long j, long j2) throws mm0 {
        super(u97Var);
        boolean z = false;
        if (u97Var.h() != 1) {
            throw new mm0(0);
        }
        t97 t97VarM = u97Var.m(0, new t97(), 0L);
        long jMax = Math.max(0L, j);
        if (!t97VarM.w && jMax != 0 && !t97VarM.s) {
            throw new mm0(1);
        }
        long jMax2 = j2 == Long.MIN_VALUE ? t97VarM.y : Math.max(0L, j2);
        long j3 = t97VarM.y;
        if (j3 != -9223372036854775807L) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                throw new mm0(2);
            }
        }
        this.n = jMax;
        this.o = jMax2;
        this.p = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
        if (t97VarM.t && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
            z = true;
        }
        this.q = z;
    }

    @Override // defpackage.vc2, defpackage.u97
    public final s97 f(int i, s97 s97Var, boolean z) {
        this.m.f(0, s97Var, z);
        long j = s97Var.p - this.n;
        long j2 = this.p;
        s97Var.i(s97Var.i, s97Var.m, 0, j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L, j, m6.q, false);
        return s97Var;
    }

    @Override // defpackage.vc2, defpackage.u97
    public final t97 m(int i, t97 t97Var, long j) {
        this.m.m(0, t97Var, 0L);
        long j2 = t97Var.B;
        long j3 = this.n;
        t97Var.B = j2 + j3;
        t97Var.y = this.p;
        t97Var.t = this.q;
        long j4 = t97Var.x;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            t97Var.x = jMax;
            long j5 = this.o;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            t97Var.x = jMax - j3;
        }
        long jU = nl7.U(j3);
        long j6 = t97Var.p;
        if (j6 != -9223372036854775807L) {
            t97Var.p = j6 + jU;
        }
        long j7 = t97Var.q;
        if (j7 != -9223372036854775807L) {
            t97Var.q = j7 + jU;
        }
        return t97Var;
    }
}
