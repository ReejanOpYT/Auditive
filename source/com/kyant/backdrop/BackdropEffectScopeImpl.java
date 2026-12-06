package com.kyant.backdrop;

import defpackage.en6;
import defpackage.ep1;
import defpackage.km1;
import defpackage.sf2;
import defpackage.th3;
import defpackage.tr5;
import defpackage.xu5;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BackdropEffectScopeImpl implements BackdropEffectScope, RuntimeShaderCache {
    public static final int $stable = 0;
    private float padding;
    private xu5 renderEffect;
    private float density = 1.0f;
    private float fontScale = 1.0f;
    private long size = 9205357640488583168L;
    private th3 layoutDirection = th3.i;
    private final RuntimeShaderCacheImpl runtimeShaderCache = new RuntimeShaderCacheImpl();

    public final void apply(sf2 sf2Var) {
        sf2Var.getClass();
        setPadding(0.0f);
        setRenderEffect(null);
        sf2Var.invoke(this);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    public float getDensity() {
        return this.density;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    public float getFontScale() {
        return this.fontScale;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    public th3 getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    public float getPadding() {
        return this.padding;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    public xu5 getRenderEffect() {
        return this.renderEffect;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public long mo38getSizeNHjbRc() {
        return this.size;
    }

    @Override // com.kyant.backdrop.RuntimeShaderCache
    public RuntimeShader obtainRuntimeShader(String str, String str2) {
        str.getClass();
        str2.getClass();
        return this.runtimeShaderCache.obtainRuntimeShader(str, str2);
    }

    public final void reset() {
        setDensity(1.0f);
        setFontScale(1.0f);
        m53setSizeuvyYCjk(9205357640488583168L);
        setLayoutDirection(th3.i);
        setPadding(0.0f);
        setRenderEffect(null);
        this.runtimeShaderCache.clear();
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public /* bridge */ int mo39roundToPxR2X_6o(long j) {
        return super.mo39roundToPxR2X_6o(j);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public /* bridge */ int mo10roundToPx0680j_4(float f) {
        return super.mo10roundToPx0680j_4(f);
    }

    public void setDensity(float f) {
        this.density = f;
    }

    public void setFontScale(float f) {
        this.fontScale = f;
    }

    public void setLayoutDirection(th3 th3Var) {
        th3Var.getClass();
        this.layoutDirection = th3Var;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    public void setPadding(float f) {
        this.padding = f;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    public void setRenderEffect(xu5 xu5Var) {
        this.renderEffect = xu5Var;
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
    public void m53setSizeuvyYCjk(long j) {
        this.size = j;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public /* bridge */ float mo11toDpGaN1DYA(long j) {
        return super.mo11toDpGaN1DYA(j);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ float mo12toDpu2uoSUM(float f) {
        return super.mo12toDpu2uoSUM(f);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public /* bridge */ long mo14toDpSizekrfVVM(long j) {
        return super.mo14toDpSizekrfVVM(j);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public /* bridge */ float mo15toPxR2X_6o(long j) {
        return super.mo15toPxR2X_6o(j);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public /* bridge */ float mo16toPx0680j_4(float f) {
        return super.mo16toPx0680j_4(f);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    public /* bridge */ tr5 toRect(km1 km1Var) {
        return super.toRect(km1Var);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public /* bridge */ long mo17toSizeXkaWNTQ(long j) {
        return super.mo17toSizeXkaWNTQ(j);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public /* bridge */ long mo18toSp0xMU5do(float f) {
        return super.mo18toSp0xMU5do(f);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ long mo19toSpkPz2Gy4(float f) {
        return super.mo19toSpkPz2Gy4(f);
    }

    public final boolean update(ep1 ep1Var) {
        ep1Var.getClass();
        float density = ep1Var.getDensity();
        float fontScale = ep1Var.getFontScale();
        long jMo153getSizeNHjbRc = ep1Var.mo153getSizeNHjbRc();
        th3 layoutDirection = ep1Var.getLayoutDirection();
        boolean z = (density == getDensity() && fontScale == getFontScale() && en6.a(jMo153getSizeNHjbRc, mo38getSizeNHjbRc()) && layoutDirection == getLayoutDirection()) ? false : true;
        if (z) {
            setDensity(density);
            setFontScale(fontScale);
            m53setSizeuvyYCjk(jMo153getSizeNHjbRc);
            setLayoutDirection(layoutDirection);
        }
        return z;
    }

    @Override // com.kyant.backdrop.BackdropEffectScope, defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ float mo13toDpu2uoSUM(int i) {
        return super.mo13toDpu2uoSUM(i);
    }

    @Override // com.kyant.backdrop.BackdropEffectScope
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ long mo40toSpkPz2Gy4(int i) {
        return super.mo40toSpkPz2Gy4(i);
    }
}
