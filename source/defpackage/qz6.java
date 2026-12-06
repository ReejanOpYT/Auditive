package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qz6 {
    public static final qz6 a = new qz6();

    public final wz6 a(Looper looper, Handler.Callback callback) {
        return new wz6(new Handler(looper, callback));
    }
}
