package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n51 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int i7 = this.g;
        int i8 = this.h;
        int i9 = this.i;
        int i10 = this.j;
        long j = this.k;
        int i11 = this.l;
        int i12 = nl7.a;
        Locale locale = Locale.US;
        StringBuilder sbR = g21.r(i, i2, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
        gn4.A(sbR, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
        gn4.A(sbR, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
        gn4.A(sbR, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
        gn4.A(sbR, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
        sbR.append(j);
        sbR.append("\n videoFrameProcessingOffsetCount=");
        sbR.append(i11);
        sbR.append("\n}");
        return sbR.toString();
    }
}
