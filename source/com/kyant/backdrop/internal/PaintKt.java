package com.kyant.backdrop.internal;

import android.graphics.BlurMaskFilter;
import com.kyant.backdrop.RuntimeShader;
import com.kyant.backdrop.RuntimeShaderKt;
import defpackage.h25;
import defpackage.pg;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PaintKt {
    public static final void blur(h25 h25Var, float f) {
        h25Var.getClass();
        ((pg) h25Var).a.setMaskFilter(f > 0.0f ? new BlurMaskFilter(f, BlurMaskFilter.Blur.NORMAL) : null);
    }

    public static final void setRuntimeShader(h25 h25Var, RuntimeShader runtimeShader) {
        h25Var.getClass();
        ((pg) h25Var).a.setShader(runtimeShader != null ? RuntimeShaderKt.asAndroidRuntimeShader(runtimeShader) : null);
    }
}
