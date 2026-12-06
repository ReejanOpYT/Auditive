package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ak5 implements jc1 {
    public final /* synthetic */ jc1 i;
    public boolean m;
    public boolean n;
    public final cn4 o = new cn4();

    public ak5(jc1 jc1Var) {
        this.i = jc1Var;
    }

    public final void a() {
        this.n = true;
        cn4 cn4Var = this.o;
        if (cn4Var.f()) {
            cn4Var.e(null);
        }
    }

    public final void b() {
        this.m = true;
        cn4 cn4Var = this.o;
        if (cn4Var.f()) {
            cn4Var.e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(dy0 dy0Var) {
        yj5 yj5Var;
        if (dy0Var instanceof yj5) {
            yj5Var = (yj5) dy0Var;
            int i = yj5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yj5Var.n = i - Integer.MIN_VALUE;
            } else {
                yj5Var = new yj5(this, dy0Var);
            }
        } else {
            yj5Var = new yj5(this, dy0Var);
        }
        Object obj = yj5Var.i;
        int i2 = yj5Var.n;
        if (i2 == 0) {
            mt.R(obj);
            yj5Var.n = 1;
            Object objC = this.o.c(yj5Var);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        this.m = false;
        this.n = false;
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(dy0 dy0Var) {
        zj5 zj5Var;
        if (dy0Var instanceof zj5) {
            zj5Var = (zj5) dy0Var;
            int i = zj5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                zj5Var.n = i - Integer.MIN_VALUE;
            } else {
                zj5Var = new zj5(this, dy0Var);
            }
        } else {
            zj5Var = new zj5(this, dy0Var);
        }
        Object obj = zj5Var.i;
        int i2 = zj5Var.n;
        cn4 cn4Var = this.o;
        if (i2 == 0) {
            mt.R(obj);
            if (!this.m && !this.n) {
                zj5Var.n = 1;
                Object objC = cn4Var.c(zj5Var);
                vz0 vz0Var = vz0.i;
                if (objC == vz0Var) {
                    return vz0Var;
                }
            }
            return Boolean.valueOf(this.m);
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        cn4Var.e(null);
        return Boolean.valueOf(this.m);
    }

    @Override // defpackage.jc1
    public final float getDensity() {
        return this.i.getDensity();
    }

    @Override // defpackage.jc1
    public final float getFontScale() {
        return this.i.getFontScale();
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
    public final int mo10roundToPx0680j_4(float f) {
        return this.i.mo10roundToPx0680j_4(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
    public final float mo11toDpGaN1DYA(long j) {
        return this.i.mo11toDpGaN1DYA(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
    public final float mo12toDpu2uoSUM(float f) {
        return this.i.mo12toDpu2uoSUM(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
    public final long mo14toDpSizekrfVVM(long j) {
        return this.i.mo14toDpSizekrfVVM(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
    public final float mo15toPxR2X_6o(long j) {
        return this.i.mo15toPxR2X_6o(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
    public final float mo16toPx0680j_4(float f) {
        return this.i.mo16toPx0680j_4(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
    public final long mo17toSizeXkaWNTQ(long j) {
        return this.i.mo17toSizeXkaWNTQ(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
    public final long mo18toSp0xMU5do(float f) {
        return this.i.mo18toSp0xMU5do(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
    public final long mo19toSpkPz2Gy4(float f) {
        return this.i.mo19toSpkPz2Gy4(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
    public final float mo13toDpu2uoSUM(int i) {
        return this.i.mo13toDpu2uoSUM(i);
    }
}
