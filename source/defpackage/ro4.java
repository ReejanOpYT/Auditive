package defpackage;

import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.NativePromise;
import org.mozilla.javascript.Scriptable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ro4 implements Callable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ ro4(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    @Override // org.mozilla.javascript.Callable
    public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return NativePromise.lambda$makeThenFinally$4(obj, context, scriptable, scriptable2, objArr);
            default:
                return NativePromise.lambda$makeCatchFinally$6(obj, context, scriptable, scriptable2, objArr);
        }
    }
}
