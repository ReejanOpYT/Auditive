package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o97 implements p54, o54 {
    public final p54 i;
    public final long m;
    public o54 n;

    public o97(p54 p54Var, long j) {
        this.i = p54Var;
        this.m = j;
    }

    @Override // defpackage.p54
    public final void B(long j, boolean z) {
        this.i.B(j - this.m, z);
    }

    @Override // defpackage.ja6
    public final void E(long j) {
        this.i.E(j - this.m);
    }

    @Override // defpackage.o54
    public final void a(p54 p54Var) {
        o54 o54Var = this.n;
        o54Var.getClass();
        o54Var.a(this);
    }

    @Override // defpackage.ia6
    public final void b(ja6 ja6Var) {
        o54 o54Var = this.n;
        o54Var.getClass();
        o54Var.b(this);
    }

    @Override // defpackage.p54
    public final long g(xy1[] xy1VarArr, boolean[] zArr, x06[] x06VarArr, boolean[] zArr2, long j) {
        x06[] x06VarArr2 = new x06[x06VarArr.length];
        int i = 0;
        while (true) {
            x06 x06Var = null;
            if (i >= x06VarArr.length) {
                break;
            }
            n97 n97Var = (n97) x06VarArr[i];
            if (n97Var != null) {
                x06Var = n97Var.i;
            }
            x06VarArr2[i] = x06Var;
            i++;
        }
        p54 p54Var = this.i;
        long j2 = this.m;
        long jG = p54Var.g(xy1VarArr, zArr, x06VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < x06VarArr.length; i2++) {
            x06 x06Var2 = x06VarArr2[i2];
            if (x06Var2 == null) {
                x06VarArr[i2] = null;
            } else {
                x06 x06Var3 = x06VarArr[i2];
                if (x06Var3 == null || ((n97) x06Var3).i != x06Var2) {
                    x06VarArr[i2] = new n97(x06Var2, j2);
                }
            }
        }
        return jG + j2;
    }

    @Override // defpackage.ja6
    public final long h() {
        long jH = this.i.h();
        if (jH == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jH + this.m;
    }

    @Override // defpackage.p54
    public final long i(long j, c76 c76Var) {
        long j2 = this.m;
        return this.i.i(j - j2, c76Var) + j2;
    }

    @Override // defpackage.p54
    public final void k() {
        this.i.k();
    }

    @Override // defpackage.p54
    public final long n(long j) {
        long j2 = this.m;
        return this.i.n(j - j2) + j2;
    }

    @Override // defpackage.ja6
    public final boolean o() {
        return this.i.o();
    }

    @Override // defpackage.p54
    public final long s() {
        long jS = this.i.s();
        if (jS == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jS + this.m;
    }

    @Override // defpackage.p54
    public final void w(o54 o54Var, long j) {
        this.n = o54Var;
        this.i.w(this, j - this.m);
    }

    @Override // defpackage.p54
    public final qd7 x() {
        return this.i.x();
    }

    @Override // defpackage.ja6
    public final boolean y(br3 br3Var) {
        ar3 ar3Var = new ar3();
        long j = br3Var.a;
        ar3Var.b = br3Var.b;
        ar3Var.c = br3Var.c;
        ar3Var.a = j - this.m;
        return this.i.y(new br3(ar3Var));
    }

    @Override // defpackage.ja6
    public final long z() {
        long jZ = this.i.z();
        if (jZ == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZ + this.m;
    }
}
