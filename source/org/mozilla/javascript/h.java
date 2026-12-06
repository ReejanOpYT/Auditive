package org.mozilla.javascript;

import java.io.Serializable;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ h(Serializable serializable, byte b) {
        this.a = b;
        this.b = serializable;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.a;
        Serializable serializable = this.b;
        switch (b) {
            case 0:
                ((NativeError.ProtoProps) serializable).setStackTraceLimit(obj);
                break;
            case 1:
                ((NativeError.ProtoProps) serializable).setPrepareStackTrace(obj);
                break;
            default:
                ((NativeError) serializable).setStackDelegated(obj);
                break;
        }
    }
}
