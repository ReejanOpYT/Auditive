package defpackage;

import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface jc1 {
    float getDensity();

    float getFontScale();

    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo10roundToPx0680j_4(float f) {
        float fMo16toPx0680j_4 = mo16toPx0680j_4(f);
        return Float.isInfinite(fMo16toPx0680j_4) ? ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE : Math.round(fMo16toPx0680j_4);
    }

    /* JADX INFO: renamed from: toDp-GaN1DYA */
    default float mo11toDpGaN1DYA(long j) {
        if (!p77.a(o77.b(j), 4294967296L)) {
            e43.b("Only Sp can convert to Px");
        }
        float[] fArr = sb2.a;
        if (getFontScale() < 1.03f) {
            return getFontScale() * o77.c(j);
        }
        rb2 rb2VarA = sb2.a(getFontScale());
        if (rb2VarA != null) {
            return rb2VarA.b(o77.c(j));
        }
        return getFontScale() * o77.c(j);
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo13toDpu2uoSUM(int i) {
        return i / getDensity();
    }

    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo14toDpSizekrfVVM(long j) {
        if (j != 9205357640488583168L) {
            return ad1.a(mo12toDpu2uoSUM(Float.intBitsToFloat((int) (j >> 32))), mo12toDpu2uoSUM(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo15toPxR2X_6o(long j) {
        if (!p77.a(o77.b(j), 4294967296L)) {
            e43.b("Only Sp can convert to Px");
        }
        return mo16toPx0680j_4(mo11toDpGaN1DYA(j));
    }

    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo16toPx0680j_4(float f) {
        return getDensity() * f;
    }

    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo17toSizeXkaWNTQ(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fMo16toPx0680j_4 = mo16toPx0680j_4(lm1.b(j));
        float fMo16toPx0680j_5 = mo16toPx0680j_4(lm1.a(j));
        return (((long) Float.floatToRawIntBits(fMo16toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fMo16toPx0680j_5)) & 4294967295L);
    }

    /* JADX INFO: renamed from: toSp-0xMU5do */
    default long mo18toSp0xMU5do(float f) {
        float[] fArr = sb2.a;
        if (getFontScale() < 1.03f) {
            return rl6.p(4294967296L, f / getFontScale());
        }
        rb2 rb2VarA = sb2.a(getFontScale());
        return rl6.p(4294967296L, rb2VarA != null ? rb2VarA.a(f) : f / getFontScale());
    }

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo19toSpkPz2Gy4(float f) {
        return mo18toSp0xMU5do(mo12toDpu2uoSUM(f));
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo12toDpu2uoSUM(float f) {
        return f / getDensity();
    }
}
