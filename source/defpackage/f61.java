package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f61 {
    public static void a(AudioTrack audioTrack, dc5 dc5Var) {
        cc5 cc5Var = dc5Var.a;
        cc5Var.getClass();
        LogSessionId logSessionId = cc5Var.a;
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        audioTrack.setLogSessionId(logSessionId);
    }
}
