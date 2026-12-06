package com.kyant.backdrop;

import defpackage.ij6;
import defpackage.jc1;
import defpackage.km1;
import defpackage.th3;
import defpackage.tr5;
import defpackage.xu5;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface BackdropEffectScope extends jc1, RuntimeShaderCache {
    @Override // defpackage.jc1
    /* synthetic */ float getDensity();

    @Override // defpackage.jc1
    /* synthetic */ float getFontScale();

    th3 getLayoutDirection();

    float getPadding();

    xu5 getRenderEffect();

    ij6 getShape();

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    long mo38getSizeNHjbRc();

    /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
    default int mo39roundToPxR2X_6o(long j) {
        return Math.round(mo15toPxR2X_6o(j));
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    /* bridge */ /* synthetic */ default int mo10roundToPx0680j_4(float f) {
        return super.mo10roundToPx0680j_4(f);
    }

    void setPadding(float f);

    void setRenderEffect(xu5 xu5Var);

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    /* bridge */ /* synthetic */ default float mo11toDpGaN1DYA(long j) {
        return super.mo11toDpGaN1DYA(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo12toDpu2uoSUM(float f) {
        return f / getDensity();
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    /* bridge */ /* synthetic */ default long mo14toDpSizekrfVVM(long j) {
        return super.mo14toDpSizekrfVVM(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toPx--R2X_6o */
    /* bridge */ /* synthetic */ default float mo15toPxR2X_6o(long j) {
        return super.mo15toPxR2X_6o(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo16toPx0680j_4(float f) {
        return getDensity() * f;
    }

    default tr5 toRect(km1 km1Var) {
        throw null;
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    /* bridge */ /* synthetic */ default long mo17toSizeXkaWNTQ(long j) {
        return super.mo17toSizeXkaWNTQ(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSp-0xMU5do */
    /* bridge */ /* synthetic */ default long mo18toSp0xMU5do(float f) {
        return super.mo18toSp0xMU5do(f);
    }

    /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
    default long mo40toSpkPz2Gy4(int i) {
        return mo18toSp0xMU5do(mo13toDpu2uoSUM(i));
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m41roundToPxR2X_6o(BackdropEffectScope backdropEffectScope, long j) {
            return BackdropEffectScope.super.mo39roundToPxR2X_6o(j);
        }

        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m42roundToPx0680j_4(BackdropEffectScope backdropEffectScope, float f) {
            return BackdropEffectScope.super.mo10roundToPx0680j_4(f);
        }

        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m43toDpGaN1DYA(BackdropEffectScope backdropEffectScope, long j) {
            return BackdropEffectScope.super.mo11toDpGaN1DYA(j);
        }

        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m44toDpu2uoSUM(BackdropEffectScope backdropEffectScope, float f) {
            return BackdropEffectScope.super.mo12toDpu2uoSUM(f);
        }

        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m46toDpSizekrfVVM(BackdropEffectScope backdropEffectScope, long j) {
            return BackdropEffectScope.super.mo14toDpSizekrfVVM(j);
        }

        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m47toPxR2X_6o(BackdropEffectScope backdropEffectScope, long j) {
            return BackdropEffectScope.super.mo15toPxR2X_6o(j);
        }

        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m48toPx0680j_4(BackdropEffectScope backdropEffectScope, float f) {
            return BackdropEffectScope.super.mo16toPx0680j_4(f);
        }

        @Deprecated
        public static tr5 toRect(BackdropEffectScope backdropEffectScope, km1 km1Var) {
            throw null;
        }

        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m49toSizeXkaWNTQ(BackdropEffectScope backdropEffectScope, long j) {
            return BackdropEffectScope.super.mo17toSizeXkaWNTQ(j);
        }

        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m50toSp0xMU5do(BackdropEffectScope backdropEffectScope, float f) {
            return BackdropEffectScope.super.mo18toSp0xMU5do(f);
        }

        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m51toSpkPz2Gy4(BackdropEffectScope backdropEffectScope, float f) {
            return BackdropEffectScope.super.mo19toSpkPz2Gy4(f);
        }

        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m45toDpu2uoSUM(BackdropEffectScope backdropEffectScope, int i) {
            return BackdropEffectScope.super.mo13toDpu2uoSUM(i);
        }

        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m52toSpkPz2Gy4(BackdropEffectScope backdropEffectScope, int i) {
            return BackdropEffectScope.super.mo40toSpkPz2Gy4(i);
        }
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ default float mo13toDpu2uoSUM(int i) {
        return super.mo13toDpu2uoSUM(i);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ default long mo19toSpkPz2Gy4(float f) {
        return super.mo19toSpkPz2Gy4(f);
    }
}
