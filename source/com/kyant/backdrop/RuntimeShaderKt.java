package com.kyant.backdrop;

import android.graphics.Shader;
import defpackage.r7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RuntimeShaderKt {
    public static final RuntimeShader RuntimeShader(String str) {
        str.getClass();
        return new AndroidRuntimeShader(r7.b(str));
    }

    public static final android.graphics.RuntimeShader asAndroidRuntimeShader(RuntimeShader runtimeShader) {
        runtimeShader.getClass();
        return ((AndroidRuntimeShader) runtimeShader).getShader();
    }

    public static final Shader asComposeShader(RuntimeShader runtimeShader) {
        runtimeShader.getClass();
        return asAndroidRuntimeShader(runtimeShader);
    }
}
