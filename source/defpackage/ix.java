package defpackage;

import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ix implements AudioManager.OnAudioFocusChangeListener {
    public final Handler a;
    public final /* synthetic */ jx b;

    public ix(jx jxVar, Handler handler) {
        this.b = jxVar;
        this.a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.a.post(new nm(this, i, (byte) 1));
    }
}
