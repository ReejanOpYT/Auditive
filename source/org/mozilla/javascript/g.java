package org.mozilla.javascript;

import java.io.Serializable;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Supplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ g(Serializable serializable, byte b) {
        this.a = b;
        this.b = serializable;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        byte b = this.a;
        Serializable serializable = this.b;
        switch (b) {
            case 0:
                return ((NativeError.ProtoProps) serializable).getStackTraceLimit();
            case 1:
                return ((NativeError.ProtoProps) serializable).getPrepareStackTrace();
            default:
                return ((NativeError) serializable).getStackDelegated();
        }
    }
}
