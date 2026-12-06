package com.dokar.quickjs.binding;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class JsFunction {
    private final boolean isAsync;
    private final String name;

    public JsFunction(String str, boolean z) {
        str.getClass();
        this.name = str;
        this.isAsync = z;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isAsync() {
        return this.isAsync;
    }
}
