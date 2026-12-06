package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x54 extends MediaRouter2$ControllerCallback {
    public final /* synthetic */ c64 a;

    public x54(c64 c64Var) {
        this.a = c64Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.l(routingController);
    }
}
