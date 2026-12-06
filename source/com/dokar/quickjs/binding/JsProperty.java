package com.dokar.quickjs.binding;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class JsProperty {
    private final boolean configurable;
    private final boolean enumerable;
    private final String name;
    private final boolean writable;

    public JsProperty(String str, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.name = str;
        this.configurable = z;
        this.writable = z2;
        this.enumerable = z3;
    }

    public final boolean getConfigurable() {
        return this.configurable;
    }

    public final boolean getEnumerable() {
        return this.enumerable;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getWritable() {
        return this.writable;
    }
}
