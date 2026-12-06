package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zy6 implements jc1, cy0 {
    public final /* synthetic */ az6 i;
    public final me0 m;
    public me0 n;
    public hh5 o = hh5.m;
    public final /* synthetic */ az6 p;

    public zy6(az6 az6Var, me0 me0Var) {
        this.p = az6Var;
        this.i = az6Var;
        this.m = me0Var;
    }

    public final Object b(hh5 hh5Var, s20 s20Var) {
        me0 me0Var = new me0(1, zc1.I(s20Var));
        me0Var.t();
        this.o = hh5Var;
        this.n = me0Var;
        return me0Var.r();
    }

    public final long c() {
        az6 az6Var = this.p;
        long jMo17toSizeXkaWNTQ = az6Var.mo17toSizeXkaWNTQ(nb1.J(az6Var).L.e());
        long j = az6Var.v;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo17toSizeXkaWNTQ >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo17toSizeXkaWNTQ & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    public final xo7 e() {
        return nb1.J(this.p).L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, gg2 gg2Var, s20 s20Var) {
        xy6 xy6Var;
        Throwable th;
        rt6 rt6Var;
        me0 me0Var;
        if (s20Var instanceof xy6) {
            xy6Var = (xy6) s20Var;
            int i = xy6Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                xy6Var.o = i - Integer.MIN_VALUE;
            } else {
                xy6Var = new xy6(this, s20Var);
            }
        } else {
            xy6Var = new xy6(this, s20Var);
        }
        Object objInvoke = xy6Var.m;
        int i2 = xy6Var.o;
        if (i2 != 0) {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rt6Var = xy6Var.i;
            try {
                mt.R(objInvoke);
                rt6Var.e(ie0.m);
                return objInvoke;
            } catch (Throwable th2) {
                th = th2;
                rt6Var.e(ie0.m);
                throw th;
            }
        }
        mt.R(objInvoke);
        if (j <= 0 && (me0Var = this.n) != null) {
            me0Var.resumeWith(new dx5(new ih5(j)));
        }
        rt6 rt6VarY = ua3.Y(this.p.getCoroutineScope(), null, null, new xt(j, this, null), 3);
        try {
            xy6Var.i = rt6VarY;
            xy6Var.o = 1;
            objInvoke = gg2Var.invoke(this, xy6Var);
            Object obj = vz0.i;
            if (objInvoke == obj) {
                return obj;
            }
            rt6Var = rt6VarY;
            rt6Var.e(ie0.m);
            return objInvoke;
        } catch (Throwable th3) {
            th = th3;
            rt6Var = rt6VarY;
            rt6Var.e(ie0.m);
            throw th;
        }
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        return mt1.i;
    }

    @Override // defpackage.jc1
    public final float getDensity() {
        return this.i.getDensity();
    }

    @Override // defpackage.jc1
    public final float getFontScale() {
        return this.i.getFontScale();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(long j, gg2 gg2Var, dy0 dy0Var) {
        yy6 yy6Var;
        if (dy0Var instanceof yy6) {
            yy6Var = (yy6) dy0Var;
            int i = yy6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yy6Var.n = i - Integer.MIN_VALUE;
            } else {
                yy6Var = new yy6(this, dy0Var);
            }
        } else {
            yy6Var = new yy6(this, dy0Var);
        }
        Object obj = yy6Var.i;
        int i2 = yy6Var.n;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    mt.R(obj);
                    return obj;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
            yy6Var.n = 1;
            Object objG = g(j, gg2Var, yy6Var);
            Object obj2 = vz0.i;
            return objG == obj2 ? obj2 : objG;
        } catch (ih5 unused) {
            return null;
        }
    }

    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        az6 az6Var = this.p;
        synchronized (az6Var.s) {
            az6Var.r.k(this);
        }
        this.m.resumeWith(obj);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public final int mo10roundToPx0680j_4(float f) {
        return this.i.mo10roundToPx0680j_4(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public final float mo11toDpGaN1DYA(long j) {
        return this.i.mo11toDpGaN1DYA(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo12toDpu2uoSUM(float f) {
        return f / this.i.getDensity();
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public final long mo14toDpSizekrfVVM(long j) {
        return this.i.mo14toDpSizekrfVVM(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public final float mo15toPxR2X_6o(long j) {
        return this.i.mo15toPxR2X_6o(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public final float mo16toPx0680j_4(float f) {
        return this.i.getDensity() * f;
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public final long mo17toSizeXkaWNTQ(long j) {
        return this.i.mo17toSizeXkaWNTQ(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public final long mo18toSp0xMU5do(float f) {
        return this.i.mo18toSp0xMU5do(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public final long mo19toSpkPz2Gy4(float f) {
        return this.i.mo19toSpkPz2Gy4(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo13toDpu2uoSUM(int i) {
        return this.i.mo13toDpu2uoSUM(i);
    }
}
