package defpackage;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e61 {
    public static void a(AudioTrack audioTrack, g61 g61Var) {
        audioTrack.setPreferredDevice(g61Var == null ? null : g61Var.a);
    }
}
