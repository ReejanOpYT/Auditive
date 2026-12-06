package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t34 extends Exception {
    public final String i;
    public final boolean m;
    public final r34 n;
    public final String o;

    public t34(pc2 pc2Var, y34 y34Var, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + pc2Var, y34Var, pc2Var.w, z, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : VideoStream.RESOLUTION_UNKNOWN) + Math.abs(i));
    }

    public t34(String str, Throwable th, String str2, boolean z, r34 r34Var, String str3) {
        super(str, th);
        this.i = str2;
        this.m = z;
        this.n = r34Var;
        this.o = str3;
    }
}
