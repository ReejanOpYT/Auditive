package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fs1 {
    public static final long[] e = new long[0];
    public final SerialDescriptor a;
    public final ma2 b;
    public long c;
    public final long[] d;

    public fs1(SerialDescriptor serialDescriptor, ma2 ma2Var) {
        serialDescriptor.getClass();
        this.a = serialDescriptor;
        this.b = ma2Var;
        int iF = serialDescriptor.f();
        if (iF <= 64) {
            this.c = iF != 64 ? (-1) << iF : 0L;
            this.d = e;
            return;
        }
        this.c = 0L;
        int i = (iF - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iF & 63) != 0) {
            jArr[i - 1] = (-1) << iF;
        }
        this.d = jArr;
    }
}
