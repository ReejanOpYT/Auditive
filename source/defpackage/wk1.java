package defpackage;

import com.auditive.app.data.local.db.DownloadedTrackEntity;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wk1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ DownloadedTrackEntity n;

    public wk1(DownloadedTrackEntity downloadedTrackEntity, sf2 sf2Var) {
        this.i = (byte) 6;
        this.n = downloadedTrackEntity;
        this.m = sf2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        DownloadedTrackEntity downloadedTrackEntity = this.n;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke(downloadedTrackEntity);
                break;
            case 1:
                sf2Var.invoke(downloadedTrackEntity);
                break;
            case 2:
                sf2Var.invoke(downloadedTrackEntity.getArtist());
                break;
            case 3:
                sf2Var.invoke(downloadedTrackEntity);
                break;
            case 4:
                sf2Var.invoke(downloadedTrackEntity);
                break;
            case 5:
                sf2Var.invoke(downloadedTrackEntity.getArtist());
                break;
            case 6:
                if (!wv6.f0(downloadedTrackEntity.getAlbum())) {
                    sf2Var.invoke(downloadedTrackEntity.getAlbum());
                }
                break;
            case 7:
                sf2Var.invoke(downloadedTrackEntity);
                break;
            case 8:
                sf2Var.invoke(downloadedTrackEntity);
                break;
            default:
                sf2Var.invoke(downloadedTrackEntity.getArtist());
                break;
        }
        return unit;
    }

    public /* synthetic */ wk1(sf2 sf2Var, DownloadedTrackEntity downloadedTrackEntity, byte b) {
        this.i = b;
        this.m = sf2Var;
        this.n = downloadedTrackEntity;
    }
}
