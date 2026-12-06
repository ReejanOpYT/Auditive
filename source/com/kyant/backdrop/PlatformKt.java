package com.kyant.backdrop;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PlatformKt {
    public static final boolean isRenderEffectSupported() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static final boolean isRuntimeShaderSupported() {
        return Build.VERSION.SDK_INT >= 33;
    }
}
