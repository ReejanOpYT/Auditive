package defpackage;

import android.media.MediaRouter;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j84 extends MediaRouter.VolumeCallback {
    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i) {
        q75 q75VarM = n75.m(routeInfo);
        if (q75VarM != null) {
            q75VarM.a.j(i);
        }
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i) {
        q75 q75VarM = n75.m(routeInfo);
        if (q75VarM != null) {
            q75VarM.a.k(i);
        }
    }
}
