package defpackage;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wv implements qx6 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ int m;

    public /* synthetic */ wv(int i, byte b) {
        this.i = b;
        this.m = i;
    }

    @Override // defpackage.qx6
    public final Object get() {
        byte b = this.i;
        int i = this.m;
        switch (b) {
            case 0:
                return new HandlerThread(xv.b(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(xv.b(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
