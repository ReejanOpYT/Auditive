package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d01 implements xa0 {
    public final xa0 b;
    public final s80 c = new s80();
    public long d;
    public long e;

    public d01(xa0 xa0Var) {
        this.b = xa0Var;
    }

    @Override // defpackage.xa0
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // defpackage.xa0
    public final Throwable b() {
        return this.b.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xa0
    public final Object c(int i, dy0 dy0Var) {
        c01 c01Var;
        if (dy0Var instanceof c01) {
            c01Var = (c01) dy0Var;
            int i2 = c01Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01Var.n = i2 - Integer.MIN_VALUE;
            } else {
                c01Var = new c01(this, dy0Var);
            }
        } else {
            c01Var = new c01(this, dy0Var);
        }
        Object objC = c01Var.i;
        int i3 = c01Var.n;
        if (i3 == 0) {
            mt.R(objC);
            d();
            if (this.c.n >= i) {
                return Boolean.TRUE;
            }
            c01Var.n = 1;
            objC = this.b.c(i, c01Var);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i3 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objC);
        }
        if (!((Boolean) objC).booleanValue()) {
            return Boolean.FALSE;
        }
        d();
        return Boolean.TRUE;
    }

    public final void d() {
        e();
        this.d += this.c.w(this.b.g());
    }

    public final void e() {
        long j = this.e;
        long j2 = this.d;
        long j3 = this.c.n;
        this.e = (j2 - j3) + j;
        this.d = j3;
    }

    @Override // defpackage.xa0
    public final s80 g() {
        d();
        return this.c;
    }

    @Override // defpackage.xa0
    public final boolean h() {
        return this.c.u() && this.b.h();
    }
}
