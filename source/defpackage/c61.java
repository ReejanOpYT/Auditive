package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c61 {
    public static lx a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return lx.d;
        }
        kx kxVar = new kx();
        boolean z2 = nl7.a > 32 && playbackOffloadSupport == 2;
        kxVar.a = true;
        kxVar.b = z2;
        kxVar.c = z;
        return kxVar.a();
    }
}
