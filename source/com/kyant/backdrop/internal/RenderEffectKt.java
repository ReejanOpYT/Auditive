package com.kyant.backdrop.internal;

import android.graphics.ColorFilter;
import android.graphics.RenderEffect;
import com.kyant.backdrop.RuntimeShader;
import com.kyant.backdrop.RuntimeShaderKt;
import defpackage.rh;
import defpackage.xu5;
import defpackage.zn0;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RenderEffectKt {
    public static final xu5 ColorFilterEffect(xu5 xu5Var, zn0 zn0Var) {
        zn0Var.getClass();
        ColorFilter colorFilter = zn0Var.a;
        if (xu5Var != null) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(colorFilter, xu5Var.a());
            renderEffectCreateColorFilterEffect.getClass();
            return new rh(renderEffectCreateColorFilterEffect);
        }
        RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(colorFilter);
        renderEffectCreateColorFilterEffect2.getClass();
        return new rh(renderEffectCreateColorFilterEffect2);
    }

    public static /* synthetic */ xu5 ColorFilterEffect$default(xu5 xu5Var, zn0 zn0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            xu5Var = null;
        }
        return ColorFilterEffect(xu5Var, zn0Var);
    }

    public static final xu5 RuntimeShaderEffect(RuntimeShader runtimeShader, String str) {
        runtimeShader.getClass();
        str.getClass();
        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(RuntimeShaderKt.asAndroidRuntimeShader(runtimeShader), str);
        renderEffectCreateRuntimeShaderEffect.getClass();
        return new rh(renderEffectCreateRuntimeShaderEffect);
    }

    public static final xu5 chain(xu5 xu5Var, xu5 xu5Var2) {
        xu5Var2.getClass();
        if (xu5Var == null) {
            return xu5Var2;
        }
        RenderEffect renderEffectCreateChainEffect = RenderEffect.createChainEffect(xu5Var2.a(), xu5Var.a());
        renderEffectCreateChainEffect.getClass();
        return new rh(renderEffectCreateChainEffect);
    }
}
