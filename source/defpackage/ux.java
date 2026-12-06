package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ux extends Exception {
    public final int i;
    public final boolean m;
    public final pc2 n;

    /* JADX WARN: Illegal instructions before constructor call */
    public ux(int i, int i2, int i3, int i4, pc2 pc2Var, boolean z, RuntimeException runtimeException) {
        StringBuilder sbR = g21.r(i, i2, "AudioTrack init failed ", " Config(", ", ");
        gn4.A(sbR, i3, ", ", i4, ") ");
        sbR.append(pc2Var);
        sbR.append(z ? " (recoverable)" : VideoStream.RESOLUTION_UNKNOWN);
        super(sbR.toString(), runtimeException);
        this.i = i;
        this.m = z;
        this.n = pc2Var;
    }
}
