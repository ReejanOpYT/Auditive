package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bb3 implements f24, ma3 {
    public final /* synthetic */ ma3 i;
    public final th3 m;

    public bb3(ma3 ma3Var, th3 th3Var) {
        this.i = ma3Var;
        this.m = th3Var;
    }

    @Override // defpackage.ma3
    public final boolean M() {
        return this.i.M();
    }

    @Override // defpackage.f24
    public final e24 V(int i, int i2, Map map, sf2 sf2Var, sf2 sf2Var2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            c43.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ab3(i, i2, map, sf2Var);
    }

    @Override // defpackage.jc1
    public final float getDensity() {
        return this.i.getDensity();
    }

    @Override // defpackage.jc1
    public final float getFontScale() {
        return this.i.getFontScale();
    }

    @Override // defpackage.ma3
    public final th3 getLayoutDirection() {
        return this.m;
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
        return this.i.mo12toDpu2uoSUM(f);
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
        return this.i.mo16toPx0680j_4(f);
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
