package defpackage;

import java.util.function.BiConsumer;
import java.util.function.Function;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.LambdaAccessorSlot;
import org.mozilla.javascript.Scriptable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jg3 implements Callable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ jg3(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    @Override // org.mozilla.javascript.Callable
    public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return LambdaAccessorSlot.lambda$setGetter$0((Function) obj, context, scriptable, scriptable2, objArr);
            default:
                return LambdaAccessorSlot.lambda$setSetter$1((BiConsumer) obj, context, scriptable, scriptable2, objArr);
        }
    }
}
