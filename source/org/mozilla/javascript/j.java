package org.mozilla.javascript;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Callable {
    public final /* synthetic */ byte i;

    public /* synthetic */ j(byte b) {
        this.i = b;
    }

    @Override // org.mozilla.javascript.Callable
    public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        switch (this.i) {
            case 0:
                return NativeMath.expm1(context, scriptable, scriptable2, objArr);
            case 1:
                return NativeMath.floor(context, scriptable, scriptable2, objArr);
            case 2:
                return NativeMath.fround(context, scriptable, scriptable2, objArr);
            case 3:
                return NativeMath.hypot(context, scriptable, scriptable2, objArr);
            case 4:
                return NativeMath.imul(context, scriptable, scriptable2, objArr);
            case 5:
                return NativeProxy.revocable(context, scriptable, scriptable2, objArr);
            case 6:
                return NativeReflect.apply(context, scriptable, scriptable2, objArr);
            case 7:
                return NativeReflect.has(context, scriptable, scriptable2, objArr);
            case 8:
                return NativeReflect.isExtensible(context, scriptable, scriptable2, objArr);
            case 9:
                return NativeReflect.ownKeys(context, scriptable, scriptable2, objArr);
            case 10:
                return NativeReflect.preventExtensions(context, scriptable, scriptable2, objArr);
            case 11:
                return NativeReflect.set(context, scriptable, scriptable2, objArr);
            case 12:
                return NativeReflect.setPrototypeOf(context, scriptable, scriptable2, objArr);
            case 13:
                return NativeReflect.construct(context, scriptable, scriptable2, objArr);
            case 14:
                return NativeReflect.defineProperty(context, scriptable, scriptable2, objArr);
            case 15:
                return NativeReflect.deleteProperty(context, scriptable, scriptable2, objArr);
            case 16:
                return NativeReflect.get(context, scriptable, scriptable2, objArr);
            case 17:
                return NativeReflect.getOwnPropertyDescriptor(context, scriptable, scriptable2, objArr);
            default:
                return NativeReflect.getPrototypeOf(context, scriptable, scriptable2, objArr);
        }
    }
}
