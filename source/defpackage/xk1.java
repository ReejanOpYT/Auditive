package defpackage;

import com.auditive.app.data.local.db.DownloadedTrackEntity;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xk1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ DownloadedTrackEntity m;
    public final /* synthetic */ gg2 n;

    public /* synthetic */ xk1(DownloadedTrackEntity downloadedTrackEntity, gg2 gg2Var, byte b) {
        this.i = b;
        this.m = downloadedTrackEntity;
        this.n = gg2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        gg2 gg2Var = this.n;
        DownloadedTrackEntity downloadedTrackEntity = this.m;
        switch (b) {
            case 0:
                if (!wv6.f0(downloadedTrackEntity.getAlbum())) {
                    gg2Var.invoke(downloadedTrackEntity.getAlbum(), downloadedTrackEntity.getArtist());
                }
                break;
            default:
                if (!wv6.f0(downloadedTrackEntity.getAlbum())) {
                    gg2Var.invoke(downloadedTrackEntity.getAlbum(), downloadedTrackEntity.getArtist());
                }
                break;
        }
        return unit;
    }
}
