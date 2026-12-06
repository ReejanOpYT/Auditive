package defpackage;

import android.media.MediaRouter;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o75 extends t74 {
    public final MediaRouter.RouteInfo a;

    public o75(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // defpackage.t74
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // defpackage.t74
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
