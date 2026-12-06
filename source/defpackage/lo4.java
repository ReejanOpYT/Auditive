package defpackage;

import java.net.HttpURLConnection;
import java.util.function.BiConsumer;
import org.mozilla.javascript.NativeObject;
import org.mozilla.javascript.Scriptable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lo4 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                NativeObject.lambda$execIdCall$0((Scriptable) obj3, obj, obj2);
                break;
            default:
                ((HttpURLConnection) obj3).addRequestProperty((String) obj, (String) obj2);
                break;
        }
    }
}
