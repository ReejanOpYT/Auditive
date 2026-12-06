package com.kyant.backdrop.effects;

import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.PlatformKt;
import com.kyant.backdrop.RuntimeShader;
import defpackage.sf2;
import defpackage.xu5;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RenderEffectKt {
    public static final void effect(BackdropEffectScope backdropEffectScope, xu5 xu5Var) {
        backdropEffectScope.getClass();
        xu5Var.getClass();
        if (PlatformKt.isRenderEffectSupported()) {
            backdropEffectScope.setRenderEffect(com.kyant.backdrop.internal.RenderEffectKt.chain(backdropEffectScope.getRenderEffect(), xu5Var));
        }
    }

    public static final void runtimeShaderEffect(BackdropEffectScope backdropEffectScope, String str, String str2, String str3, sf2 sf2Var) {
        backdropEffectScope.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        sf2Var.getClass();
        if (PlatformKt.isRuntimeShaderSupported()) {
            RuntimeShader runtimeShaderObtainRuntimeShader = backdropEffectScope.obtainRuntimeShader(str, str2);
            sf2Var.invoke(runtimeShaderObtainRuntimeShader);
            backdropEffectScope.setRenderEffect(com.kyant.backdrop.internal.RenderEffectKt.chain(backdropEffectScope.getRenderEffect(), com.kyant.backdrop.internal.RenderEffectKt.RuntimeShaderEffect(runtimeShaderObtainRuntimeShader, str3)));
        }
    }
}
