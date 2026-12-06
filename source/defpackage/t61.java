package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t61 {
    public final q90 a;
    public final kv5 b;
    public final d30 c;
    public final k31 d;
    public final long e;
    public final long f;

    public t61(long j, kv5 kv5Var, d30 d30Var, q90 q90Var, long j2, k31 k31Var) {
        this.e = j;
        this.b = kv5Var;
        this.c = d30Var;
        this.f = j2;
        this.a = q90Var;
        this.d = k31Var;
    }

    public final t61 a(long j, kv5 kv5Var) throws k40 {
        long jO;
        long jO2;
        k31 k31VarD = this.b.d();
        k31 k31VarD2 = kv5Var.d();
        if (k31VarD == null) {
            return new t61(j, kv5Var, this.c, this.a, this.f, k31VarD);
        }
        if (!k31VarD.r()) {
            return new t61(j, kv5Var, this.c, this.a, this.f, k31VarD2);
        }
        long jX = k31VarD.x(j);
        if (jX == 0) {
            return new t61(j, kv5Var, this.c, this.a, this.f, k31VarD2);
        }
        l5.k(k31VarD2);
        long jS = k31VarD.s();
        long jB = k31VarD.b(jS);
        long j2 = jX + jS;
        long j3 = j2 - 1;
        long jC = k31VarD.c(j3, j) + k31VarD.b(j3);
        long jS2 = k31VarD2.s();
        long jB2 = k31VarD2.b(jS2);
        long j4 = this.f;
        if (jC != jB2) {
            if (jC < jB2) {
                throw new k40();
            }
            if (jB2 < jB) {
                jO2 = j4 - (k31VarD2.o(jB, j) - jS);
            } else {
                jO = k31VarD.o(jB2, j) - jS2;
            }
            return new t61(j, kv5Var, this.c, this.a, jO2, k31VarD2);
        }
        jO = j2 - jS2;
        jO2 = jO + j4;
        return new t61(j, kv5Var, this.c, this.a, jO2, k31VarD2);
    }

    public final long b(long j) {
        k31 k31Var = this.d;
        l5.k(k31Var);
        return k31Var.e(this.e, j) + this.f;
    }

    public final long c(long j) {
        long jB = b(j);
        k31 k31Var = this.d;
        l5.k(k31Var);
        return (k31Var.y(this.e, j) + jB) - 1;
    }

    public final long d() {
        k31 k31Var = this.d;
        l5.k(k31Var);
        return k31Var.x(this.e);
    }

    public final long e(long j) {
        long jF = f(j);
        k31 k31Var = this.d;
        l5.k(k31Var);
        return k31Var.c(j - this.f, this.e) + jF;
    }

    public final long f(long j) {
        k31 k31Var = this.d;
        l5.k(k31Var);
        return k31Var.b(j - this.f);
    }

    public final boolean g(long j, long j2) {
        k31 k31Var = this.d;
        l5.k(k31Var);
        return k31Var.r() || j2 == -9223372036854775807L || e(j) <= j2;
    }
}
