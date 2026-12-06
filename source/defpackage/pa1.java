package defpackage;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pa1 implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pa1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                oz4 oz4Var = va1.j;
                ((va1) obj).e();
                break;
            default:
                spatializer.getClass();
                Log.i("MusicPlayer", "System Spatializer available changed: " + z);
                ((ci4) obj).b();
                break;
        }
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                oz4 oz4Var = va1.j;
                ((va1) obj).e();
                break;
            default:
                spatializer.getClass();
                Log.i("MusicPlayer", "System Spatializer enabled changed: " + z);
                ((ci4) obj).b();
                break;
        }
    }
}
