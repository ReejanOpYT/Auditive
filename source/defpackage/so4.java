package defpackage;

import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.NativePromise;
import org.mozilla.javascript.Scriptable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class so4 implements Callable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Scriptable m;
    public final /* synthetic */ Callable n;
    public final /* synthetic */ Object o;

    public /* synthetic */ so4(Scriptable scriptable, Callable callable, Object obj, byte b) {
        this.i = b;
        this.m = scriptable;
        this.n = callable;
        this.o = obj;
    }

    @Override // org.mozilla.javascript.Callable
    public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        switch (this.i) {
            case 0:
                return NativePromise.lambda$makeThenFinally$5(this.m, this.n, this.o, context, scriptable, scriptable2, objArr);
            default:
                return NativePromise.lambda$makeCatchFinally$7(this.m, this.n, this.o, context, scriptable, scriptable2, objArr);
        }
    }
}
