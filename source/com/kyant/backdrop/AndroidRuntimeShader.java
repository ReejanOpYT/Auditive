package com.kyant.backdrop;

import defpackage.l13;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidRuntimeShader implements RuntimeShader {
    public static final int $stable = 8;
    private final android.graphics.RuntimeShader shader;

    public AndroidRuntimeShader(android.graphics.RuntimeShader runtimeShader) {
        runtimeShader.getClass();
        this.shader = runtimeShader;
    }

    public final android.graphics.RuntimeShader getShader() {
        return this.shader;
    }

    @Override // com.kyant.backdrop.RuntimeShader
    /* JADX INFO: renamed from: setColorUniform-4WTKRHQ, reason: not valid java name */
    public void mo25setColorUniform4WTKRHQ(String str, long j) {
        str.getClass();
        this.shader.setColorUniform(str, l13.H(j));
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setFloatUniform(String str, float[] fArr) {
        str.getClass();
        fArr.getClass();
        this.shader.setFloatUniform(str, fArr);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setIntUniform(String str, int[] iArr) {
        str.getClass();
        iArr.getClass();
        this.shader.setIntUniform(str, iArr);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setFloatUniform(String str, float f, float f2) {
        str.getClass();
        this.shader.setFloatUniform(str, f, f2);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setIntUniform(String str, int i, int i2) {
        str.getClass();
        this.shader.setIntUniform(str, i, i2);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setFloatUniform(String str, float f, float f2, float f3) {
        str.getClass();
        this.shader.setFloatUniform(str, f, f2, f3);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setIntUniform(String str, int i, int i2, int i3) {
        str.getClass();
        this.shader.setIntUniform(str, i, i2, i3);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setFloatUniform(String str, float f, float f2, float f3, float f4) {
        str.getClass();
        this.shader.setFloatUniform(str, f, f2, f3, f4);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setIntUniform(String str, int i, int i2, int i3, int i4) {
        str.getClass();
        this.shader.setIntUniform(str, i, i2, i3, i4);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setFloatUniform(String str, float f) {
        str.getClass();
        this.shader.setFloatUniform(str, f);
    }

    @Override // com.kyant.backdrop.RuntimeShader
    public void setIntUniform(String str, int i) {
        str.getClass();
        this.shader.setIntUniform(str, i);
    }
}
