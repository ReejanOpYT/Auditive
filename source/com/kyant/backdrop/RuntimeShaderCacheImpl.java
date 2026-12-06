package com.kyant.backdrop;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RuntimeShaderCacheImpl implements RuntimeShaderCache {
    public static final int $stable = 8;
    private final Map<String, RuntimeShader> runtimeShaders = new LinkedHashMap();

    public final void clear() {
        this.runtimeShaders.clear();
    }

    @Override // com.kyant.backdrop.RuntimeShaderCache
    public RuntimeShader obtainRuntimeShader(String str, String str2) {
        str.getClass();
        str2.getClass();
        Map<String, RuntimeShader> map = this.runtimeShaders;
        RuntimeShader RuntimeShader = map.get(str);
        if (RuntimeShader == null) {
            RuntimeShader = RuntimeShaderKt.RuntimeShader(str2);
            map.put(str, RuntimeShader);
        }
        return RuntimeShader;
    }
}
