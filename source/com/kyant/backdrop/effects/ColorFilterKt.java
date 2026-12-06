package com.kyant.backdrop.effects;

import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.PlatformKt;
import defpackage.co0;
import defpackage.zn0;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ColorFilterKt {
    private static final zn0 VibrantColorFilter = colorControlsColorFilter$default(0.0f, 0.0f, 1.5f, 3, null);

    public static final void colorControls(BackdropEffectScope backdropEffectScope, float f, float f2, float f3) {
        backdropEffectScope.getClass();
        if (f == 0.0f && f2 == 1.0f && f3 == 1.0f) {
            return;
        }
        colorFilter(backdropEffectScope, colorControlsColorFilter(f, f2, f3));
    }

    public static /* synthetic */ void colorControls$default(BackdropEffectScope backdropEffectScope, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 1.0f;
        }
        colorControls(backdropEffectScope, f, f2, f3);
    }

    private static final zn0 colorControlsColorFilter(float f, float f2, float f3) {
        float f4 = 1.0f - f3;
        float f5 = ((0.5f - (f2 * 0.5f)) + f) * 255.0f;
        float f6 = 0.213f * f4 * f2;
        float f7 = 0.715f * f4 * f2;
        float f8 = f4 * 0.072f * f2;
        float f9 = f2 * f3;
        return new co0(new float[]{f6 + f9, f7, f8, 0.0f, f5, f6, f7 + f9, f8, 0.0f, f5, f6, f7, f9 + f8, 0.0f, f5, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ zn0 colorControlsColorFilter$default(float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 1.0f;
        }
        return colorControlsColorFilter(f, f2, f3);
    }

    public static final void colorFilter(BackdropEffectScope backdropEffectScope, zn0 zn0Var) {
        backdropEffectScope.getClass();
        zn0Var.getClass();
        if (PlatformKt.isRenderEffectSupported()) {
            backdropEffectScope.setRenderEffect(com.kyant.backdrop.internal.RenderEffectKt.ColorFilterEffect(backdropEffectScope.getRenderEffect(), zn0Var));
        }
    }

    public static final void opacity(BackdropEffectScope backdropEffectScope, float f) {
        backdropEffectScope.getClass();
        colorFilter(backdropEffectScope, new co0(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f}));
    }

    public static final void vibrancy(BackdropEffectScope backdropEffectScope) {
        backdropEffectScope.getClass();
        colorFilter(backdropEffectScope, VibrantColorFilter);
    }
}
