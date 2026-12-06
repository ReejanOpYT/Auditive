package org.mozilla.javascript;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Callable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ e(Object obj, Object obj2, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
    }

    @Override // org.mozilla.javascript.Callable
    public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((Interpreter.CallFrame) obj).lambda$equals$0(this.n, context, scriptable, scriptable2, objArr);
            default:
                return ((NativePromise.PromiseAnyRejector) obj).lambda$reject$0((NativePromise.PromiseElementResolver) this.n, context, scriptable, scriptable2, objArr);
        }
    }
}
