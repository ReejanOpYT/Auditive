package defpackage;

import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.LambdaConstructor;
import org.mozilla.javascript.NativePromise;
import org.mozilla.javascript.NativeSymbol;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.typedarrays.NativeArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ao4 implements Callable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ LambdaConstructor m;

    public /* synthetic */ ao4(LambdaConstructor lambdaConstructor, byte b) {
        this.i = b;
        this.m = lambdaConstructor;
    }

    @Override // org.mozilla.javascript.Callable
    public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        byte b = this.i;
        LambdaConstructor lambdaConstructor = this.m;
        switch (b) {
            case 0:
                return NativeArrayBuffer.lambda$init$0(lambdaConstructor, context, scriptable, scriptable2, objArr);
            case 1:
                return NativePromise.lambda$init$0(lambdaConstructor, context, scriptable, scriptable2, objArr);
            case 2:
                return NativePromise.lambda$init$1(lambdaConstructor, context, scriptable, scriptable2, objArr);
            default:
                return NativeSymbol.lambda$init$0(lambdaConstructor, context, scriptable, scriptable2, objArr);
        }
    }
}
