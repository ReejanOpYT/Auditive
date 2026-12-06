package com.kyant.backdrop.effects;

import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.PlatformKt;
import defpackage.v50;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class BlurKt {
    /* JADX INFO: renamed from: blur-3YTHUZs, reason: not valid java name */
    public static final void m54blur3YTHUZs(BackdropEffectScope backdropEffectScope, float f, int i) {
        backdropEffectScope.getClass();
        if (PlatformKt.isRenderEffectSupported() && f > 0.0f) {
            if ((i != 0 || backdropEffectScope.getRenderEffect() != null) && f > backdropEffectScope.getPadding()) {
                backdropEffectScope.setPadding(f);
            }
            backdropEffectScope.setRenderEffect(new v50(backdropEffectScope.getRenderEffect(), f, f, i));
        }
    }

    /* JADX INFO: renamed from: blur-3YTHUZs$default, reason: not valid java name */
    public static void m55blur3YTHUZs$default(BackdropEffectScope backdropEffectScope, float f, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        m54blur3YTHUZs(backdropEffectScope, f, i);
    }
}
